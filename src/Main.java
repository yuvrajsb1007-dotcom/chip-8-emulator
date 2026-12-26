public class Main {

    public static void main(String[] args) {

        Chip8 emulator = new Chip8();

        System.out.println("CHIP-8 Emulator Started!");

        System.out.println("Memory Size: " +
            emulator.memory.length);

        System.out.println("Registers: " +
            emulator.V.length);

    }
}

