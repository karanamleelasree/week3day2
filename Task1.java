import java.util.ArrayList;

class Task1{
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        int [] patientId={1,2,3,4,5,6};
        int searchId = 4;
        int low =0;
        int foundIndex =-1;
        int high = patientId.length-1;
        while(low<=high){
            int mid = low+(high-low)/2;//average
            if(patientId[mid]==searchId){
                foundIndex =mid;
                break;
            }
            else if(patientId[mid]<searchId){
                    low =mid+1;
            }
            else{
                high=mid-1;
            }
        }
        if(foundIndex!=-1){
            System.out.println("patient id exists..");
        }
        else{
            System.out.println("Patient id does not exist.");
        }
    }
}