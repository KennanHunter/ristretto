import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

// This is testing that various FileDescriptor interactions properly reflect
// the Java arbitrary file descriptors for stdOut, stdErr, and stdIn
public class Test {
    public static void main(String[] args) throws Exception {
        new FileOutputStream(FileDescriptor.out).getFD().sync();

        System.out.println("sync on stdout: no-op ok");

        new FileOutputStream(FileDescriptor.err).getFD().sync();

        System.out.println("sync on stderr: no-op ok");

        FileInputStream in = new FileInputStream(FileDescriptor.in);

        try {
            long n = in.getChannel().size();
            System.out.println("channel size (non-regular branch): " + n);
        } catch (IOException e) {
            System.out.println("non-seekable ok: " + e.getMessage());
        }

        long skipped = System.in.skip(10);

        System.out.println("skip(10) returned: " + skipped);
    }
}
