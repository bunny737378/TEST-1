package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class nf8 {
    public final short a;
    public final short b;
    public final short c;

    /* JADX WARN: Multi-variable type inference failed */
    public nf8(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nf8)) {
            return false;
        }
        nf8 nf8Var = (nf8) obj;
        return this.a == nf8Var.a && this.b == nf8Var.b && this.c == nf8Var.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + bjb.b(this.b, Integer.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        return bjb.r(cg5.s(this.a, this.b, "LogoFrame(backdrop=", ", logoWidth=", ", logoHeight="), this.c, ")");
    }
}
