package demo.desk;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import java.time.LocalDate;
@SpringBootApplication
public class DeskApplication {
 public static void main(String[] args) { SpringApplication.run(DeskApplication.class,args); }
 @Bean CommandLineRunner seed(DeskRepository repo) {
  return args -> { if (repo.all().isEmpty()) {
  repo.insert("1",new DeskRecord.Input("Incorrect mailbox routing","Service reviewer","Queue routing","Drafted","DRILL-17",LocalDate.now().plusDays(2),"Check whether the operator notices the proposed inbox is wrong.",4));
  repo.insert("2",new DeskRecord.Input("Duplicate document category","Intake team","Document sorting","Rehearsing","DRILL-18",LocalDate.now().plusDays(6),"Test whether a reviewer can keep the original category.",3));
  repo.insert("3",new DeskRecord.Input("Omitted deadline in summary","Operations mentor","Summary review","Debriefed","DRILL-19",LocalDate.now().plusDays(10),"Reviewer compared the source, dismissed the summary and noted the missing date.",5));
  repo.insert("4",new DeskRecord.Input("Unexpected language queue","Service reviewer","Queue routing","Drafted","DRILL-21",LocalDate.now().plusDays(14),"Practise replacing the suggested queue using fictional examples.",4));
  repo.insert("5",new DeskRecord.Input("Conflicting document labels","Intake team","Document sorting","Rehearsing","DRILL-22",LocalDate.now().plusDays(18),"Observe how the reviewer handles two conflicting suggestions.",3));
  repo.insert("6",new DeskRecord.Input("Unsupported claim in summary","Operations mentor","Summary review","Debriefed","DRILL-23",LocalDate.now().plusDays(22),"Reviewer dismissed the unsupported claim and recorded the correct wording.",6));
  }};
 }
}
