package defpackage;

import android.util.Log;
import java.io.DataInputStream;
import java.io.File;
import java.io.FileFilter;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.CoderResult;
import java.nio.charset.CodingErrorAction;
import java.security.MessageDigest;
import java.util.zip.CRC32;
import java.util.zip.CheckedOutputStream;

/* JADX INFO: loaded from: classes.dex */
public class b13 {
    public boolean a;
    public Object b;

    public b13(File file, String str, boolean z) {
        this.b = new File(new File(file, "RevenueCat"), str);
        this.a = z;
    }

    public static long b(OutputStream outputStream, String str) throws IOException {
        CoderResult coderResultEncode;
        CoderResult coderResultFlush;
        CharsetEncoder charsetEncoderNewEncoder = g52.a.newEncoder();
        CodingErrorAction codingErrorAction = CodingErrorAction.REPORT;
        CharsetEncoder charsetEncoderOnUnmappableCharacter = charsetEncoderNewEncoder.onMalformedInput(codingErrorAction).onUnmappableCharacter(codingErrorAction);
        CRC32 crc32 = new CRC32();
        CheckedOutputStream checkedOutputStream = new CheckedOutputStream(outputStream, crc32);
        char[] cArr = new char[65536];
        CharBuffer charBufferWrap = CharBuffer.wrap(cArr);
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(262144);
        int iRemaining = 0;
        int i = 0;
        while (true) {
            int iMin = Math.min(65536 - iRemaining, str.length() - i);
            int i2 = i + iMin;
            str.getChars(i, i2, cArr, iRemaining);
            boolean z = i2 == str.length();
            charBufferWrap.position(0);
            charBufferWrap.limit(iRemaining + iMin);
            byteBufferAllocate.getClass();
            do {
                coderResultEncode = charsetEncoderOnUnmappableCharacter.encode(charBufferWrap, byteBufferAllocate, z);
                coderResultEncode.getClass();
                if (coderResultEncode.isError()) {
                    coderResultEncode.throwException();
                }
                checkedOutputStream.write(byteBufferAllocate.array(), 0, byteBufferAllocate.position());
                byteBufferAllocate.clear();
            } while (!coderResultEncode.isUnderflow());
            iRemaining = charBufferWrap.remaining();
            if (iRemaining > 0) {
                System.arraycopy(cArr, charBufferWrap.position(), cArr, 0, iRemaining);
            }
            if (i2 >= str.length()) {
                break;
            }
            i = i2;
        }
        do {
            coderResultFlush = charsetEncoderOnUnmappableCharacter.flush(byteBufferAllocate);
            coderResultFlush.getClass();
            if (coderResultFlush.isError()) {
                coderResultFlush.throwException();
            }
            checkedOutputStream.write(byteBufferAllocate.array(), 0, byteBufferAllocate.position());
            byteBufferAllocate.clear();
        } while (!coderResultFlush.isUnderflow());
        return crc32.getValue();
    }

    public final void a() {
        File file = (File) this.b;
        if (file.exists()) {
            if (file.renameTo(new File(file.getParentFile(), file.getName() + ".trash" + System.nanoTime()))) {
                return;
            }
            yb5.j0(file);
        }
    }

    public final File c(String str) {
        File file = (File) this.b;
        v92 v92Var = w92.Companion;
        byte[] bytes = str.getBytes(g52.a);
        bytes.getClass();
        u92 u92Var = u92.SHA256;
        v92Var.getClass();
        u92Var.getClass();
        byte[] bArrDigest = MessageDigest.getInstance(u92Var.b()).digest(bytes);
        bArrDigest.getClass();
        return new File(file, leg.W0(bArrDigest));
    }

    public final void d() {
        this.a = false;
    }

    public void e(byte b) {
        ((n67) this.b).writeLong(b);
    }

    public final void f(char c) {
        ((n67) this.b).c(c);
    }

    public void g(int i) {
        ((n67) this.b).writeLong(i);
    }

    public void h(long j) {
        ((n67) this.b).writeLong(j);
    }

    public void i(short s) {
        ((n67) this.b).writeLong(s);
    }

    public void j(String str) {
        str.getClass();
        ((n67) this.b).f(str);
    }

    public final String k(String str, long j) {
        str.getClass();
        try {
            FileInputStream fileInputStream = new FileInputStream(c(str));
            try {
                long size = fileInputStream.getChannel().size();
                if (size <= 2147483647L) {
                    byte[] bArr = new byte[(int) size];
                    new DataInputStream(fileInputStream).readFully(bArr);
                    CRC32 crc32 = new CRC32();
                    crc32.update(bArr);
                    if (crc32.getValue() == j) {
                        String str2 = new String(bArr, g52.a);
                        fileInputStream.close();
                        return str2;
                    }
                }
                fileInputStream.close();
                return null;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    nal.g(fileInputStream, th);
                    throw th2;
                }
            }
        } catch (FileNotFoundException unused) {
            return null;
        } catch (IOException e) {
            Log.e("[Purchases] - ERROR", "Failed to read payload from disk.", e);
            return null;
        }
    }

    public final Long n(String str, String str2) {
        File[] fileArrListFiles;
        str.getClass();
        str2.getClass();
        File file = (File) this.b;
        if (!file.exists()) {
            File parentFile = file.getParentFile();
            if (parentFile != null && (fileArrListFiles = parentFile.listFiles(new FileFilter() { // from class: u7b
                @Override // java.io.FileFilter
                public final boolean accept(File file2) {
                    String name = file2.getName();
                    name.getClass();
                    return edg.E0(name, ((File) this.a.b).getName() + ".trash", false);
                }
            })) != null) {
                for (File file2 : fileArrListFiles) {
                    file2.getClass();
                    yb5.j0(file2);
                }
            }
            if (!file.mkdirs()) {
                Log.e("[Purchases] - ERROR", "Failed to create payload directory: " + file);
                return null;
            }
        }
        File fileC = c(str);
        File file3 = new File(file, fileC.getName() + ".tmp");
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file3);
            try {
                long jB = b(fileOutputStream, str2);
                if (this.a) {
                    fileOutputStream.getFD().sync();
                }
                fileOutputStream.close();
                if (file3.renameTo(fileC)) {
                    return Long.valueOf(jB);
                }
                return null;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    nal.g(fileOutputStream, th);
                    throw th2;
                }
            }
        } catch (IOException e) {
            Log.e("[Purchases] - ERROR", "Failed to persist payload to disk.", e);
            return null;
        }
    }

    public final void o(d8l d8lVar) {
        if (this.a) {
            nuk.h("BillingLogger", "Skipping logging since initialization failed.");
            return;
        }
        try {
            ((bm2) this.b).r(new gq0(d8lVar, frb.q), new vbd((byte) 14));
        } catch (Throwable unused) {
            nuk.h("BillingLogger", "logging failed.");
        }
    }

    public b13(n67 n67Var) {
        this.b = n67Var;
        this.a = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ b13(int i, Object obj) {
        this.b = obj;
        this.a = i;
    }

    public final void l() {
    }

    public final void m() {
    }
}
