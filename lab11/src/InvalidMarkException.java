
// Custom Exception
// When we create a CustomException it needs to extend any Exception class
// The root of the Exception -> Exeception
// You want the Exception to be as specific as possible
// Best practice - get the closest one, eg if it is file related maybe FileException is sufficient
public class InvalidMarkException  extends Exception{


    public InvalidMarkException(String message){
        super(message);
    }

}
