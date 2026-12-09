package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class f2f {
    public final byte[] a;
    public final byte[] b;
    public final byte[] c;
    public final byte[] d;
    public final byte[] e;

    public f2f(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5) {
        this.a = bArr;
        this.b = bArr2;
        this.c = bArr3;
        this.d = bArr4;
        this.e = bArr5;
    }

    public final byte[] a() {
        return this.e;
    }

    public final byte[] b() {
        return this.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!f2f.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        f2f f2fVar = (f2f) obj;
        return Arrays.equals(this.a, f2fVar.a) && Arrays.equals(this.b, f2fVar.b) && Arrays.equals(this.c, f2fVar.c) && Arrays.equals(this.d, f2fVar.d) && Arrays.equals(this.e, f2fVar.e);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.e) + ((Arrays.hashCode(this.d) + ((Arrays.hashCode(this.c) + ((Arrays.hashCode(this.b) + (Arrays.hashCode(this.a) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "Signature(intermediateKey=" + Arrays.toString(this.a) + ", intermediateKeyExpiration=" + Arrays.toString(this.b) + ", intermediateKeySignature=" + Arrays.toString(this.c) + ", salt=" + Arrays.toString(this.d) + ", payload=" + Arrays.toString(this.e) + ')';
    }
}
