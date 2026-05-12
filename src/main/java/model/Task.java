package model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.Setter;
import lombok.ToString;

@Data
@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class Task {

	private int user_id;
	private int task_id;
	@NonNull
	private String task_title;
	private String task_description;
	private String priority;
	private String status;
	private String deadline;

}
