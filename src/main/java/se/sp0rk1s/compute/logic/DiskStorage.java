package se.sp0rk1s.compute.logic;

import net.minecraft.server.MinecraftServer;
import net.minecraft.world.level.storage.LevelResource;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.UUID;

public class DiskStorage {
	/*private static final String FOLDER_NAME = "compute/disks";

	private final Path spoolDir;

	public DiskStorage(MinecraftServer server) throws IOException {
		this.spoolDir = server.getWorldPath(LevelResource.ROOT).resolve(FOLDER_NAME);
		Files.createDirectories(this.spoolDir);
	}

	public Path getBlobPath(UUID spoolId) {
		return spoolDir.resolve(spoolId + ".bin");
	}

	public byte[] read(UUID spoolId) throws IOException {
		Path path = getBlobPath(spoolId);
		if (!Files.exists(path)) {
			return new byte[CAPACITY_BYTES];
		}
		return Files.readAllBytes(path);
	}

	public void write(UUID spoolId, byte[] data) throws IOException {
		if (data.length > CAPACITY_BYTES) {
			throw new IllegalArgumentException("Spool data exceeds 8 MB capacity");
		}
		Path path = getBlobPath(spoolId);
		Files.write(
			path,
			data,
			StandardOpenOption.CREATE,
			StandardOpenOption.WRITE,
			StandardOpenOption.TRUNCATE_EXISTING
		);
	}*/
}