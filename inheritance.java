class vehicle {
    void start() {
        System.out.println("starting");
    }

}
class ride extends vehicle {
    void stop() {
        System.out.println("Stopping");
    }
}
class main {
    public static void main(String[] args) {
        ride s1 = new ride();
        s1.start();
        s1.stop();
    }
}







