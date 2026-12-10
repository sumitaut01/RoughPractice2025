package basics.filehandling.serialization_Deseri;

import java.io.*;

/**
 * Object serialization: a {@link Student} (which implements {@link java.io.Serializable})
 * is written to student.ser with {@link java.io.ObjectOutputStream}. Notes: with Jackson
 * or similar you would not need Serializable or Object streams - JSON is the modern
 * choice.
 *
 * <p>NOTE: the stream is not closed/flushed, so the file may be incomplete until the JVM
 * exits; wrap it in try-with-resources.
 */
public class R_1Serialization {

//    Summary
//    Task	Class Used
//    Serialize object	ObjectOutputStream
//    Deserialize object	ObjectInputStream
//    Mark class	Implements Serializable
//            Skip fields	Mark them transient

    public static void main(String[] args) throws IOException {
        Student s = new Student( 25,"sumit");
        FileOutputStream fos = new FileOutputStream("student.ser");
ObjectOutputStream objectOutputStream=new ObjectOutputStream(fos);

        objectOutputStream.writeObject(s);
        System.out.println("Object serialized to student.ser");

    }

}

//note when jackson is used we dont need this implements or object i/o stream
class Student implements Serializable {
    int age;
    String name;

    public Student(int age, String name) {
        this.age = age;
        this.name = name;
    }
}
