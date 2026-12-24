package se.sp0rk1s.compute.logic;

import net.minecraft.server.MinecraftServer;
import net.minecraft.world.level.storage.LevelResource;

// Java
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

// Compute
import se.sp0rk1s.compute.items.DiskItem;
import static se.sp0rk1s.compute.Compute.LOGGER;
import static se.sp0rk1s.compute.registration.ModComponents.DISK_CAPACITY;
import static se.sp0rk1s.compute.registration.ModComponents.DISK_ID;

public class ComputeFileManager {
	private static final String FOLDER_NAME = "compute/disks";
	private static final int SIZE_LIMIT = 64*1024*1024;
	private final Path spoolDir;

	public ComputeFileManager(MinecraftServer server) throws IOException {
		this.spoolDir = server.getWorldPath(LevelResource.ROOT).resolve(FOLDER_NAME);
		Files.createDirectories(this.spoolDir);
	}

	public Path getBlobPath(int id) {
		return spoolDir.resolve(id + ".bin");
	}

	public byte[] read(DiskItem disk) throws IOException {
		int capacity = disk.components().getOrDefault(DISK_CAPACITY.get(), -1);
		int id = disk.components().getOrDefault(DISK_ID.get(), -1);

		if (capacity < 0) {
			LOGGER.warn("Cannot read from disk without \"disk_size\"");
			return new byte[0];
		} else if (id == -1) {
			LOGGER.warn("Cannot read from disk without \"disk_id\"");
			return new byte[capacity];
		}

		Path path = getBlobPath(id);
		if (!Files.exists(path)) {
			return new byte[capacity];
		}
		try (InputStream in = Files.newInputStream(path)) {
			byte[] buffer = new byte[capacity];
			try (InputStream stream = Files.newInputStream(path)) {
				stream.readNBytes(buffer, 0, capacity);
			}
			return buffer;
		}
	}

	public void write(DiskItem disk, byte[] data) throws IOException {
		int capacity = disk.components().getOrDefault(DISK_CAPACITY.get(), -1);
		int id = disk.components().getOrDefault(DISK_ID.get(), -1);

		if (capacity < 0) {
			LOGGER.warn("Cannot write to disk without disk_size");
			return;
		} else if (id == -1) {
			LOGGER.warn("Cannot write to disk without disk_id");
			return;
		} else if (data.length > capacity) {
            LOGGER.warn("Given more bytes than fits disk_size, discarding {} bytes", capacity - data.length);
			return;
		}

		Path path = getBlobPath(id);
		Files.write(
			path,
			data,
			StandardOpenOption.CREATE,
			StandardOpenOption.WRITE,
			StandardOpenOption.TRUNCATE_EXISTING
		);
	}
	
	public void destroy(DiskItem disk) {
		int disk_id = disk.components().getOrDefault(DISK_ID.get(), -1);
		destroy(disk_id);
	}
	
	public void destroy(int disk_id) {
		Path path = getBlobPath(disk_id);
		try {
			Files.delete(path);
		} catch (IOException exception) {
            LOGGER.warn("Could not read disk with disk_id: {}", disk_id);
		}
	}
}