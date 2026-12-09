package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class sh0 extends ph0 {
    public final char F;
    public final int G;
    public final int H;
    public final String I;
    public final String J;

    public sh0(char c, int i, int i2, String str, String str2) {
        str2.getClass();
        this.F = c;
        this.G = i;
        this.H = i2;
        this.I = str;
        this.J = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sh0)) {
            return false;
        }
        sh0 sh0Var = (sh0) obj;
        return this.F == sh0Var.F && this.G == sh0Var.G && this.H == sh0Var.H && this.I.equals(sh0Var.I) && e77.i(this.J, sh0Var.J);
    }

    public final int hashCode() {
        return this.J.hashCode() + bjb.e(bjb.b(this.H, bjb.b(this.G, Character.hashCode(this.F) * 31, 31), 31), 31, this.I);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AstFencedCodeBlock(fenceChar=");
        sb.append(this.F);
        sb.append(", fenceLength=");
        sb.append(this.G);
        sb.append(", fenceIndent=");
        fk2.u(this.H, ", info=", this.I, ", literal=", sb);
        return tb2.q(sb, this.J, ")");
    }
}
