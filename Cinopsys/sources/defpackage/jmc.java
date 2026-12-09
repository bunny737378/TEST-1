package defpackage;

import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.util.NoSuchElementException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public final class jmc implements Closeable {
    public static final Logger y = Logger.getLogger(jmc.class.getName());
    public final RandomAccessFile q;
    public int t;
    public int u;
    public gmc v;
    public gmc w;
    public final byte[] x;

    public jmc(File file) throws IOException {
        byte[] bArr = new byte[16];
        this.x = bArr;
        if (!file.exists()) {
            File file2 = new File(file.getPath() + ".tmp");
            RandomAccessFile randomAccessFile = new RandomAccessFile(file2, "rwd");
            try {
                randomAccessFile.setLength(4096L);
                randomAccessFile.seek(0L);
                byte[] bArr2 = new byte[16];
                int[] iArr = {4096, 0, 0, 0};
                int i = 0;
                for (int i2 = 0; i2 < 4; i2++) {
                    E(bArr2, i, iArr[i2]);
                    i += 4;
                }
                randomAccessFile.write(bArr2);
                randomAccessFile.close();
                if (!file2.renameTo(file)) {
                    w46.k("Rename failed!");
                    throw null;
                }
            } catch (Throwable th) {
                randomAccessFile.close();
                throw th;
            }
        }
        RandomAccessFile randomAccessFile2 = new RandomAccessFile(file, "rwd");
        this.q = randomAccessFile2;
        randomAccessFile2.seek(0L);
        randomAccessFile2.readFully(bArr);
        int iP = p(0, bArr);
        this.t = iP;
        if (iP <= randomAccessFile2.length()) {
            this.u = p(4, bArr);
            int iP2 = p(8, bArr);
            int iP3 = p(12, bArr);
            this.v = m(iP2);
            this.w = m(iP3);
            return;
        }
        throw new IOException("File is truncated. Expected length: " + this.t + ", Actual length: " + randomAccessFile2.length());
    }

    public static void E(byte[] bArr, int i, int i2) {
        bArr[i] = (byte) (i2 >> 24);
        bArr[i + 1] = (byte) (i2 >> 16);
        bArr[i + 2] = (byte) (i2 >> 8);
        bArr[i + 3] = (byte) i2;
    }

    public static int p(int i, byte[] bArr) {
        return ((bArr[i] & 255) << 24) + ((bArr[i + 1] & 255) << 16) + ((bArr[i + 2] & 255) << 8) + (bArr[i + 3] & 255);
    }

    public final void B(int i, int i2, int i3, int i4) throws IOException {
        int[] iArr = {i, i2, i3, i4};
        int i5 = 0;
        int i6 = 0;
        while (true) {
            byte[] bArr = this.x;
            if (i5 >= 4) {
                RandomAccessFile randomAccessFile = this.q;
                randomAccessFile.seek(0L);
                randomAccessFile.write(bArr);
                return;
            } else {
                E(bArr, i6, iArr[i5]);
                i6 += 4;
                i5++;
            }
        }
    }

    public final void c(byte[] bArr) {
        int iZ;
        int length = bArr.length;
        synchronized (this) {
            if (length >= 0) {
                if (length <= bArr.length) {
                    g(length);
                    boolean zL = l();
                    if (zL) {
                        iZ = 16;
                    } else {
                        gmc gmcVar = this.w;
                        iZ = z(gmcVar.a + 4 + gmcVar.b);
                    }
                    gmc gmcVar2 = new gmc(iZ, length);
                    E(this.x, 0, length);
                    w(this.x, iZ, 4);
                    w(bArr, iZ + 4, length);
                    B(this.t, this.u + 1, zL ? iZ : this.v.a, iZ);
                    this.w = gmcVar2;
                    this.u++;
                    if (zL) {
                        this.v = gmcVar2;
                    }
                }
            }
            throw new IndexOutOfBoundsException();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        this.q.close();
    }

    public final void g(int i) throws IOException {
        int i2 = i + 4;
        int iY = this.t - y();
        if (iY >= i2) {
            return;
        }
        int i3 = this.t;
        do {
            iY += i3;
            i3 <<= 1;
        } while (iY < i2);
        RandomAccessFile randomAccessFile = this.q;
        randomAccessFile.setLength(i3);
        randomAccessFile.getChannel().force(true);
        gmc gmcVar = this.w;
        int iZ = z(gmcVar.a + 4 + gmcVar.b);
        if (iZ < this.v.a) {
            FileChannel channel = randomAccessFile.getChannel();
            channel.position(this.t);
            long j = iZ - 4;
            if (channel.transferTo(16L, j, channel) != j) {
                throw new AssertionError("Copied insufficient number of bytes!");
            }
        }
        int i4 = this.w.a;
        int i5 = this.v.a;
        if (i4 < i5) {
            int i6 = (this.t + i4) - 16;
            B(i3, this.u, i5, i6);
            this.w = new gmc(i6, this.w.b);
        } else {
            B(i3, this.u, i5, i4);
        }
        this.t = i3;
    }

    public final synchronized void i(imc imcVar) {
        int iZ = this.v.a;
        for (int i = 0; i < this.u; i++) {
            gmc gmcVarM = m(iZ);
            imcVar.a(new hmc(this, gmcVarM), gmcVarM.b);
            iZ = z(gmcVarM.a + 4 + gmcVarM.b);
        }
    }

    public final synchronized boolean l() {
        return this.u == 0;
    }

    public final gmc m(int i) throws IOException {
        if (i == 0) {
            return gmc.c;
        }
        RandomAccessFile randomAccessFile = this.q;
        randomAccessFile.seek(i);
        return new gmc(i, randomAccessFile.readInt());
    }

    public final synchronized void r() {
        if (l()) {
            throw new NoSuchElementException();
        }
        if (this.u == 1) {
            synchronized (this) {
                try {
                    B(4096, 0, 0, 0);
                    this.u = 0;
                    gmc gmcVar = gmc.c;
                    this.v = gmcVar;
                    this.w = gmcVar;
                    if (this.t > 4096) {
                        RandomAccessFile randomAccessFile = this.q;
                        randomAccessFile.setLength(4096L);
                        randomAccessFile.getChannel().force(true);
                    }
                    this.t = 4096;
                } catch (Throwable th) {
                    throw th;
                }
            }
        } else {
            gmc gmcVar2 = this.v;
            int iZ = z(gmcVar2.a + 4 + gmcVar2.b);
            v(iZ, this.x, 0, 4);
            int iP = p(0, this.x);
            B(this.t, this.u - 1, iZ, this.w.a);
            this.u--;
            this.v = new gmc(iZ, iP);
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(jmc.class.getSimpleName());
        sb.append("[fileLength=");
        sb.append(this.t);
        sb.append(", size=");
        sb.append(this.u);
        sb.append(", first=");
        sb.append(this.v);
        sb.append(", last=");
        sb.append(this.w);
        sb.append(", element lengths=[");
        try {
            i(new lbb(sb));
        } catch (IOException e) {
            y.log(Level.WARNING, "read error", (Throwable) e);
        }
        sb.append("]]");
        return sb.toString();
    }

    public final void v(int i, byte[] bArr, int i2, int i3) throws IOException {
        int iZ = z(i);
        int i4 = iZ + i3;
        int i5 = this.t;
        RandomAccessFile randomAccessFile = this.q;
        if (i4 <= i5) {
            randomAccessFile.seek(iZ);
            randomAccessFile.readFully(bArr, i2, i3);
            return;
        }
        int i6 = i5 - iZ;
        randomAccessFile.seek(iZ);
        randomAccessFile.readFully(bArr, i2, i6);
        randomAccessFile.seek(16L);
        randomAccessFile.readFully(bArr, i2 + i6, i3 - i6);
    }

    public final void w(byte[] bArr, int i, int i2) throws IOException {
        int iZ = z(i);
        int i3 = iZ + i2;
        int i4 = this.t;
        RandomAccessFile randomAccessFile = this.q;
        if (i3 <= i4) {
            randomAccessFile.seek(iZ);
            randomAccessFile.write(bArr, 0, i2);
            return;
        }
        int i5 = i4 - iZ;
        randomAccessFile.seek(iZ);
        randomAccessFile.write(bArr, 0, i5);
        randomAccessFile.seek(16L);
        randomAccessFile.write(bArr, i5, i2 - i5);
    }

    public final int y() {
        if (this.u == 0) {
            return 16;
        }
        gmc gmcVar = this.w;
        int i = gmcVar.a;
        int i2 = this.v.a;
        return i >= i2 ? (i - i2) + 4 + gmcVar.b + 16 : (((i + 4) + gmcVar.b) + this.t) - i2;
    }

    public final int z(int i) {
        int i2 = this.t;
        return i < i2 ? i : (i + 16) - i2;
    }
}
