package se.sp0rk1s.compute.logic;

import com.mojang.blaze3d.shaders.Program;

import java.io.Console;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

public final class RiscVCore {

    private final static int LUI        = 0b0110111;
    private final static int AUIPC      = 0b0010111;
    private final static int JUMP       = 0b1101111;
    private final static int JUMP_R     = 0b1100111;
    private final static int BRANCH     = 0b1100011;
    private final static int LOAD       = 0b0000011;
    private final static int STORE      = 0b0100011;
    private final static int INT_I_R    = 0b0010011;
    private final static int INT_R_R    = 0b0110011;
    private final static int FENCE      = 0b0001111;
    private final static int ENV        = 0b1110011;

    private final static int OP_BEQ     = 0b000;
    private final static int OP_BNE     = 0b001;
    private final static int OP_BLT     = 0b100;
    private final static int OP_BGE     = 0b101;
    private final static int OP_BLTU    = 0b110;
    private final static int OP_BGEU    = 0b111;

    private final static int OP_LB      = 0b000;
    private final static int OP_LH      = 0b001;
    private final static int OP_LW      = 0b010;
    private final static int OP_LBU     = 0b100;
    private final static int OP_LHU     = 0b101;

    private final static int OP_SB      = 0b000;
    private final static int OP_SH      = 0b001;
    private final static int OP_SW      = 0b010;

    private final static int OP_ADDI    = 0b000;
    private final static int OP_SLTI    = 0b010;
    private final static int OP_SLTIU   = 0b011;
    private final static int OP_XORI    = 0b100;
    private final static int OP_ORI     = 0b110;
    private final static int OP_ANDI    = 0b111;
    private final static int OP_SLLI    = 0b001;
    private final static int OP_SRLIAI  = 0b101;

    private final static int OP_ADDSUB  = 0b000;
    private final static int OP_SLL     = 0b001;
    private final static int OP_SLT     = 0b010;
    private final static int OP_SLTU    = 0b011;
    private final static int OP_XOR     = 0b100;
    private final static int OP_SRLSRA  = 0b101;
    private final static int OP_OR      = 0b110;
    private final static int OP_AND     = 0b111;

    private final static int OP_FENCE   = 0b000;
    private final static int OP_FENCE_I = 0b001;

    public final ByteBuffer Memory;

    private final int[] opcodeCache = new int[2048];
    private final int[] rdCache     = new int[2048];
    private final int[] rs1Cache    = new int[2048];
    private final int[] rs2Cache    = new int[2048];
    private final int[] immCache    = new int[2048];

    private final int[] regs = new int[32];
    private int ProgramCounter = 0;

    public RiscVCore(int memorySize) {
        Memory = ByteBuffer.allocate(memorySize).order(ByteOrder.LITTLE_ENDIAN);
        Memory.putInt(0,  0b000000000000_00000_000_00101_0010011); // addi x5, x0, 0      (accumulator = 0)
        Memory.putInt(4,  0b000000000000_00000_000_00110_0010011); // addi x6, x0, 0      (counter i = 0)
        Memory.putInt(8,  0b010000000000_00000_000_01010_0010011); // addi x10, x0, 1024  (target mem addr = 1024)
        Memory.putInt(12, 0b0000000_00110_00101_000_00101_0110011); // add  x5, x5, x6     (acc += i)
        Memory.putInt(16, 0b000000000001_00110_001_11100_0010011); // slli x28, x6, 1     (temp = i << 1)
        Memory.putInt(20, 0b0000000_11100_00101_100_00101_0110011); // xor  x5, x5, x28    (acc ^= temp)
        Memory.putInt(24, 0b000000000001_00110_000_00110_0010011); // addi x6, x6, 1      (i++)
        Memory.putInt(28, 0b0000000_00110_01010_010_00000_0100011); // sw   x6, 0(x10)     (mem[1024] = i)
        Memory.putInt(32, 0b11111110110111111111_00000_1101111); // jal  x0, -20
    }

    public void Execute(int cycles) {
        if (cycles <= 0) {
            throw new IllegalArgumentException();
        }
        int pc = ProgramCounter;
        for (int cycle = 0; cycle <= cycles; cycle++) {
            int instruction = Memory.getInt(pc);
            int opcode = instruction & (1 << 7) - 1;
            switch (opcode) {
                case LUI -> { // U-TYPE
                    int imm = instruction & 0xFFFFF000;
                    int rd = (instruction >>> 7) & ((1 << 5) - 1);
                    regs[rd] = imm;
                } case AUIPC -> { // U-TYPE
                    int imm = instruction & 0xFFFFF000;
                    int rd = (instruction >>> 7) & ((1 << 5) - 1);
                    regs[rd] = pc + imm;
                } case BRANCH -> { // B-TYPE
                    int funct3 = (instruction >>> 12) & 0b111;
                    int imm = (((instruction >> 31) << 12)
                            | (((instruction >>> 7) & 0x1) << 11)
                            | (((instruction >>> 25) & 0x3F) << 5)
                            | (((instruction >>> 8) & 0xF) << 1)) - 4;
                    int rs1 = (instruction >>> 15) & ((1 << 5) - 1);
                    int rs2 = (instruction >>> 20) & ((1 << 5) - 1);
                    switch (funct3) {
                        case OP_BEQ  -> pc += regs[rs1] == regs[rs2] ? imm : 0;
                        case OP_BNE  -> pc += regs[rs1] != regs[rs2] ? imm : 0;
                        case OP_BLT  -> pc += regs[rs1] < regs[rs2] ? imm : 0;
                        case OP_BLTU -> pc += Integer.compareUnsigned(regs[rs1], regs[rs2]) < 0 ? imm : 0;
                        case OP_BGE  -> pc += regs[rs1] >= regs[rs2] ? imm : 0;
                        case OP_BGEU -> pc += Integer.compareUnsigned(regs[rs1], regs[rs2]) >= 0 ? imm: 0;
                    }
                } case JUMP -> { // J-TYPE
                    int imm = ((instruction >> 31) << 20)
                            | (((instruction >>> 12) & 0xFF) << 12)
                            | (((instruction >>> 20) & 0x1) << 11)
                            | (((instruction >>> 21) & 0x3FF) << 1);
                    int rd = (instruction >>> 7) & ((1 << 5) - 1);
                    regs[rd] = pc + 4;
                    pc += imm - 4;
                } case JUMP_R -> { // I-TYPE
                    int imm = instruction >> 20;
                    int rs1 = (instruction >>> 15) & ((1 << 5) - 1);
                    int rd = (instruction >>> 7) & ((1 << 5) - 1);
                    int addr = (regs[rs1] + imm) & 0xFFFFFFFE;
                    regs[rd] = pc + 4;
                    pc = addr - 4;
                } case LOAD -> { // I-TYPE
                    int funct3 = (instruction >>> 12) & 0b111;
                    int addr = (instruction >> 20) + regs[(instruction >>> 15) & ((1 << 5) - 1)];
                    int rd = (instruction >>> 7) & ((1 << 5) - 1);
                    switch (funct3) {
                        case OP_LW  -> regs[rd] = Memory.getInt(addr);
                        case OP_LH  -> regs[rd] = Memory.getShort(addr);
                        case OP_LHU -> regs[rd] = Memory.getShort(addr) & 0xFFFF;
                        case OP_LB  -> regs[rd] = Memory.get(addr);
                        case OP_LBU -> regs[rd] = Memory.get(addr) & 0xFF;
                    }
                } case STORE -> { // S-TYPE
                    int funct3 = (instruction >>> 12) & 0b111;
                    int imm = (instruction >> 25) << 5 | (instruction >>> 7) & 0b00011111;
                    int rs1 = (instruction >>> 15) & ((1 << 5) - 1);
                    int addr = imm + regs[rs1];
                    int rs2 = (instruction >>> 20) & ((1 << 5) - 1);
                    switch (funct3) {
                        case OP_SB -> Memory.put(addr, (byte) regs[rs2]);
                        case OP_SH -> Memory.putShort(addr, (short) regs[rs2]);
                        case OP_SW -> Memory.putInt(addr, regs[rs2]);
                    }
                } case INT_I_R -> { // I-TYPE
                    int funct3 = (instruction >>> 12) & 0b111;
                    int imm = instruction >> 20;
                    int rs1 = (instruction >>> 15) & ((1 << 5) - 1);
                    int rd = (instruction >>> 7) & ((1 << 5) - 1);
                    switch (funct3) {
                        case OP_ADDI   -> regs[rd] = regs[rs1] + imm;
                        case OP_SLTI   -> regs[rd] = (regs[rs1] < imm) ? 1 : 0;
                        case OP_SLTIU  -> regs[rd] = (Integer.compareUnsigned(regs[rs1], imm) < 0) ? 1 : 0;
                        case OP_ORI    -> regs[rd] = regs[rs1] | imm;
                        case OP_ANDI   -> regs[rd] = regs[rs1] & imm;
                        case OP_XORI   -> regs[rd] = regs[rs1] ^ imm;
                        case OP_SLLI   -> regs[rd] = regs[rs1] << (imm & 0b00011111);
                        case OP_SRLIAI -> {
                            int shamt = imm & 0b00011111;
                            int funct7 = (imm >>> 5) & 0b1111111;
                            regs[rd] = funct7 == 0b0100000 ? (regs[rs1] >> shamt) : (regs[rs1] >>> shamt);
                        }
                    }
                } case INT_R_R -> { // R-TYPE
                    int funct3 = (instruction >>> 12) & 0b111;
                    int funct7 = (instruction >>> 25) & 0b1111111;
                    int rs1 = (instruction >>> 15) & ((1 << 5) - 1);
                    int rs2 = (instruction >>> 20) & ((1 << 5) - 1);
                    int rd = (instruction >>> 7) & ((1 << 5) - 1);
                    switch (funct3) {
                        case OP_ADDSUB -> regs[rd] = funct7 != 0b0100000 ? regs[rs1] + regs[rs2] : regs[rs1] - regs[rs2];
                        case OP_SLL    -> regs[rd] = regs[rs1] >>> (regs[rs2] & 0x1F);
                        case OP_SLT    -> regs[rd] = regs[rs1] < regs[rs2] ? 1 : 0;
                        case OP_SLTU   -> regs[rd] = (Integer.compareUnsigned(regs[rs1], regs[rs2]) < 0) ? 1 : 0;
                        case OP_XOR    -> regs[rd] = regs[rs1] ^ regs[rs2];
                        case OP_SRLSRA -> regs[rd] = funct7 != 0b0100000 ? regs[rs1] << (regs[rs2] & 0x1F) : regs[rs1] >> (regs[rs2] & 0x1F);
                        case OP_OR     -> regs[rd] = regs[rs1] | regs[rs2];
                        case OP_AND    -> regs[rd] = regs[rs1] & regs[rs2];
                    }
                }
            }
            regs[0] = 0;
            pc += 4;
        }
        ProgramCounter = pc;
    }

    public static void main(String[] args) {
        var core = new RiscVCore(4096);
        long startTime = System.nanoTime();
        core.Execute(100000000);
        long endTime = System.nanoTime();
        long durationInNanos = endTime - startTime;
        int cycles = core.Memory.getInt(1024);
        System.out.println(cycles);
        System.out.println(durationInNanos / 1000000);
    }
}