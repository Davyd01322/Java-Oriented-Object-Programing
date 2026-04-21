class InvalidPairException extends Exception {
    private int error = 0;

    InvalidPairException(){
        this.error = 0;
    }

    InvalidPairException(int a){
        this.error = a;
    }

    public String toString(){
        return String.format("InvalidPairException: %d is not in domain", this.error);
    }
}