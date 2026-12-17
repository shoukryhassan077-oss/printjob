public class PrintJob {
    private String jobID;
    private String studentName;
    private String documentName;
    private int pages;

    // con
public PrintJob(String jobID,String studentName,String documentName,int pages) {
    this.jobID=jobID;
    this.studentName=studentName;
    this.documentName=documentName;
    this.pages=pages;

}

    public String getJobID() {
        return jobID;
    }

    public String getStudentName() {
        return studentName;
    }

    public String getDocumentName() {
        return documentName;

    }

    public int getPages() {
        return pages;
    }

    public void display(){
        System.out.println("jobid:"+jobID+",student:"+studentName+",document:"+documentName+",pages:"+pages);

    }
}

