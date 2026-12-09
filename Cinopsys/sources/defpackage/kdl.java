package defpackage;

import java.util.Arrays;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes2.dex */
public final class kdl implements Comparable {
    public static final /* synthetic */ long u = gf0.a.objectFieldOffset(kdl.class.getDeclaredField("t"));
    public final String q;
    public volatile Object t;

    public /* synthetic */ kdl(String str, byte[] bArr) {
        this.q = str;
        this.t = bArr;
    }

    public final /* synthetic */ String a() {
        return this.q;
    }

    public final /* synthetic */ void b(byte[] bArr) {
        byte[][] bArr2;
        kdl kdlVar;
        int i = 0;
        while (true) {
            Object obj = this.t;
            if (!(obj instanceof byte[])) {
                byte[][] bArr3 = (byte[][]) obj;
                while (true) {
                    int length = bArr3.length;
                    if (i >= length) {
                        bArr2 = (byte[][]) Arrays.copyOf(bArr3, length + 1);
                        bArr2[length] = bArr;
                        break;
                    } else if (Arrays.equals(bArr, bArr3[i])) {
                        return;
                    } else {
                        i++;
                    }
                }
            } else {
                byte[] bArr4 = (byte[]) obj;
                if (Arrays.equals(bArr, bArr4)) {
                    return;
                }
                i = 1;
                bArr2 = new byte[][]{bArr4, bArr};
            }
            byte[][] bArr5 = bArr2;
            while (true) {
                Unsafe unsafe = gf0.a;
                long j = u;
                kdlVar = this;
                if (unsafe.compareAndSwapObject(kdlVar, j, obj, bArr5)) {
                    return;
                }
                if (unsafe.getObjectVolatile(kdlVar, j) != obj) {
                    break;
                } else {
                    this = kdlVar;
                }
            }
            this = kdlVar;
        }
    }

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(Object obj) {
        return this.q.compareTo((String) obj);
    }
}
