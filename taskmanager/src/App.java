// Online Java Compiler
// Use this editor to write, compile and run your Java code online

import java.util.Scanner;

class Task{
 private String text;
 private int status; // "1: active, 0: done"
 
 public Task(String text, int status){
   this.text = text;
   this.status = status;
 }
 
 public int setStatus(int status){
 
   if(status == 1 || status == 0){
     this.status = status;
     return 1; // done
   }
   else{
     return 0; // failed
   }
 }
 
  public int getStatus(){
   return this.status; // done
 }
 
 
 
 
 
 public int setText(String text){
   this.text = text;
   return 1; // done
 }

 public String getText(){
   return this.text; // done
 }
 
}

class TaskManager{
    public Task[] taskList;
    
    
    public TaskManager(){
        this.taskList = new Task[0];
    }
    
    public void addTask(Task newTask){
 
        int l = this.taskList.length;
        Task[] new_list = new Task[l+1]; // expand task list
        new_list[l] = newTask; // add task 
        this.taskList = new_list; // set variables

    }
    
    public Boolean hasTask(String taskText){
 
        int l = this.taskList.length;
        if(l == 0){
          return false;
        }
        for(int i = 0; i < l; i ++){
        	if(this.taskList[i].getText().equals(taskText)){
            return true;
            }
        }
        return false;
     
    }
    
    public void removeTask(String taskText){
    	if( this.hasTask(taskText)){
          int l = this.taskList.length;
          Task[] newList = new Task[l-1];
          int removed = 0;
          
          for(int i = 0; i < l; i ++){
          	if(this.taskList[i].getText().equals(taskText)){
            newList[i - removed] = this.taskList[i];
            }else{
            removed = 1;
            }
          }
          this.taskList = newList;
        }
        
     
    }
    
    public void setStatus(String taskText, int status){
    	// empty tasklist
        int l = this.taskList.length;
        if(l == 0){
        return;
        }
        // simple linear search
        for(int i = 0; i < l; i ++){
          if(this.taskList[i].getText().equals(taskText)){
            this.taskList[i].setStatus(status);
            return;
          }
        }
        return;
        
    }
    
    public int getStatus(String taskText){
        int l = this.taskList.length;
        if(l == 0){
        
        // error in the function
        return 2;
        }
        for(int i = 0; i < l; i ++){
            if(this.taskList[i].getText().equals(taskText)){
                return this.taskList[i].getStatus();
            }
        }
        return 2;
        
    }
    
    void listTasks(){
      if (this.taskList.length <= 0){
        System.out.println("empty tasklist");
        return;
      }

      for(int i = 0; i < this.taskList.length; i ++){
        Task task = this.taskList[i];
        String text = task.getText();
        int status = task.getStatus();
        String statusText;
        if (status == 1){
          statusText = "active";
        }else{
          statusText = "done";
        }

        System.out.println("text: "+ text + ", status: " + statusText);
      }
    }

}

class Control{
  Scanner input; 
  TaskManager manager;
  public Control(){
    this.input = new Scanner(System.in);
    this.manager = new TaskManager();
  }

  String  getLineInput(){
    return this.input.nextLine();
  }

  int  getIntInput(){
    int value = this.input.nextInt();
    this.input.nextLine();
    return value;
  }


  void help(){
    System.out.println(
      """
      comands available:
      # add task
      # remove task
      # update task
      # list task
      # close system
      """
    );
  }

  void addTask(){
    System.out.println("write the task text");
    String text = this.getLineInput();
    System.out.println("write the task status (1: active, 0: done )");
    int status = this.getIntInput();
    Task new_Task = new Task(text, status);
    this.manager.addTask(new_Task);
  }

  void renmoveTask(){
    System.out.println("write the task text");
    String text = this.getLineInput();;
    this.manager.removeTask(text);
  }

  void updateTask(){
      System.out.println("write the task text");
    String text = this.getLineInput();
    System.out.println("write the task new status (1: active, 0: done )");
    int status = this.getIntInput();
    this.manager.setStatus(text,status);
  }


  void Run(){
    Boolean running = true;
    this.help();
    while( running ){
      System.out.println(" waiting comand:");
      String input = this.getLineInput();

      switch (input) {
        case "add task":
          this.addTask();
          break;
        
        case "remove task":
          this.renmoveTask();
          break;
        
        case "update task":
          this.updateTask();
          break;
        
        case "list tasks":
          this.manager.listTasks();
          break;

        case "close system":
          running = false;
          break;
      
        default:
          break;
      }
    }
  }


}
public class App {
    public static void main (String[] args) {
        //System.out.println("Try programiz.pro");
        
        Control control = new Control();
        control.Run(); 
        
    }
}







