public class Init extends UserProcess {

    public Init() {

        // it creates the UserProcess with the name "Init"
        super("Init");
    }

    @Override
    public void run() {


        /*
         * the Init is a UserProcess, so it must wait
         * until kernel schedules it for first time
         */
        acquire();

        /*
         * ask kernel to create the Console.
         *
         * PID 0 is a kernel
         *
         * data[0] contains process object that
         * kernel should register
         */
        Message createConsole = new Message(
                0,
                Kernel.KernelMessageType.createProcess.ordinal(),
                new Console()
        );

        sendMessage(createConsole);

        /*
         * give scheduler an opportunity to check
         * whether Init's quantum has expired.
         */
        cooperate();

        /*
         * ask kernel to create HelloWorld
         */
        Message createHelloWorld = new Message(
                0,
                Kernel.KernelMessageType.createProcess.ordinal(),
                new HelloWorld()
        );

        sendMessage(createHelloWorld);

        cooperate();

        /*
         * ask kernel to create GoodbyeWorld
         */
        Message createGoodbyeWorld = new Message(
                0,
                Kernel.KernelMessageType.createProcess.ordinal(),
                new GoodbyeWorld()
        );

        sendMessage(createGoodbyeWorld);

        cooperate();

        /*
         * Init has already finished creating those processes
         * it's responsible for. tell kernel that Init should
         * exit
         */
        Message exitMessage = new Message(
                0,
                Kernel.KernelMessageType.exit.ordinal()
        );

        sendMessage(exitMessage);
    }
}
