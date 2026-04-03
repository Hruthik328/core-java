class Salon {

    String services[] = new String[7];
    int index;

    public boolean addService(String service) {
        boolean isServiceAdded = false;

        if (index < services.length) {
            if (service != null && !service.isEmpty()) {

                services[index++] = service;
                isServiceAdded = true;

            } else {
                System.out.println(service + " is not valid");
            }
        } else {
            System.out.println("Services list is full");
        }

        return isServiceAdded;
    }

    public void getAddServices() {
        for (String service : services)
            System.out.println(service);
    }
}