package se.sp0rk1s.compute.logic;

import java.io.Console;

public final class RiscVCore {

    private final static int LUI        = 0b0110111;
    private final static int AUIPC      = 0b0010111;
    private final static int JUMP       = 0b1101111;
    private final static int JUMP_R     = 0b1100111;
    private final static int B_TYPE     = 0b1100011;
    private final static int LOAD       = 0b0000011;
    private final static int STORE      = 0b0100011;
    private final static int INT_I_R    = 0b0010011;
    private final static int INT_SHIFT  = 0b0010011;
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

    private final static int OP_SLLI    = 0b100;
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

    public final int[] Memory;

    private final int[] opcodeCache = new int[2048];
    private final int[] rdCache     = new int[2048];
    private final int[] rs1Cache    = new int[2048];
    private final int[] rs2Cache    = new int[2048];
    private final int[] immCache    = new int[2048];

    private final int[] regs = new int[32];
    private final int pc = 0;

    public RiscVCore(int MemorySize) {
        Memory = new int[MemorySize];
        Memory[0] = 0b000100100000_00000_000_10010_0010011;
        Memory[1] = 0b0000000_10010_00000_010_01111_0100011;
        //Memory[2] = 0b0001001_10010_00000_010_01111_0000011;
    }

    public void Execute(int cycles) {
        if (cycles <= 0) {
            throw new IllegalArgumentException();
        }
        for (int cycle = 0; cycle <= cycles; cycle++) {
            int instruction = Memory[cycle];
            int opcode = instruction & (1 << 7) - 1;
            switch (opcode) {
                case LOAD -> { // I-TYPE
                    int funct3 = (instruction >>> 12) & 0b111;
                    int imm = instruction >> 20;
                    int rs1 = (instruction >>> 15) & ((1 << 5) - 1);
                    int rd = (instruction >>> 7) & ((1 << 5) - 1);
                    switch (funct3) {
                        case OP_LB -> {}
                        //case OP_LH -> {}
                        case OP_LW -> { regs[rd] = Memory[imm + regs[rs1]]; }
                        //case OP_LBU -> {}
                        //case OP_LHU -> {}
                    }
                } case STORE -> { // S-TYPE
                    int funct3 = (instruction >>> 12) & 0b111;
                    int imm = (instruction >> 25) << 5 | (instruction >>> 7) & 0b00011111;
                    int rs1 = (instruction >>> 15) & ((1 << 5) - 1);
                    int rs2 = (instruction >>> 20) & ((1 << 5) - 1);
                    switch (funct3) {
                        case OP_SB -> {}
                        //case OP_SH -> {}
                        case OP_SW -> { Memory[imm + regs[rs1]] = regs[rs2]; }
                    }
                } case INT_I_R -> { // I-TYPE
                    int funct3 = (instruction >>> 12) & 0b111;
                    int imm = instruction >> 20;
                    int rs1 = (instruction >>> 15) & ((1 << 5) - 1);
                    int rd = (instruction >>> 7) & ((1 << 5) - 1);
                    switch (funct3) {
                        case OP_ADDI -> { regs[rd] = regs[rs1] + imm; }
                        case OP_SLTI -> { regs[rd] = (regs[rs1] < imm) ? 1 : 0; }
                        case OP_SLTIU -> { regs[rd] = (Integer.compareUnsigned(regs[rs1], imm) < 0) ? 1 : 0; }
                    }
                }
            }
            regs[0] = 0;
        }
    }

    public static void main(String[] args) {
        var core = new RiscVCore(1024);
        core.Execute(4);

    }
}