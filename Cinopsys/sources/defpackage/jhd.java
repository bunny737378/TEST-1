package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class jhd implements fje {
    public final vb3 a;
    public final vb3 b;
    public final vb3 c;
    public final vb3 d;

    public jhd(vb3 vb3Var, vb3 vb3Var2, vb3 vb3Var3, vb3 vb3Var4) {
        this.a = vb3Var;
        this.b = vb3Var2;
        this.c = vb3Var3;
        this.d = vb3Var4;
    }

    public static jhd b(jhd jhdVar, vb3 vb3Var, vb3 vb3Var2, vb3 vb3Var3, vb3 vb3Var4, int i) {
        if ((i & 1) != 0) {
            vb3Var = jhdVar.a;
        }
        if ((i & 2) != 0) {
            vb3Var2 = jhdVar.b;
        }
        if ((i & 4) != 0) {
            vb3Var3 = jhdVar.c;
        }
        if ((i & 8) != 0) {
            vb3Var4 = jhdVar.d;
        }
        jhdVar.getClass();
        return new jhd(vb3Var, vb3Var2, vb3Var3, vb3Var4);
    }

    @Override // defpackage.fje
    public final uua a(long j, eh7 eh7Var, w04 w04Var) {
        float fH = this.a.h(j, w04Var);
        float fH2 = this.b.h(j, w04Var);
        float fH3 = this.c.h(j, w04Var);
        float fH4 = this.d.h(j, w04Var);
        float fB = ysf.b(j);
        float f = fH + fH4;
        if (f > fB) {
            float f2 = fB / f;
            fH *= f2;
            fH4 *= f2;
        }
        float f3 = fH2 + fH3;
        if (f3 > fB) {
            float f4 = fB / f3;
            fH2 *= f4;
            fH3 *= f4;
        }
        if (fH < 0.0f || fH2 < 0.0f || fH3 < 0.0f || fH4 < 0.0f) {
            StringBuilder sbT = cg5.t("Corner size in Px can't be negative(topStart = ", fH, ", topEnd = ", fH2, ", bottomEnd = ");
            sbT.append(fH3);
            sbT.append(", bottomStart = ");
            sbT.append(fH4);
            sbT.append(")!");
            m17.a(sbT.toString());
        }
        if (fH + fH2 + fH3 + fH4 == 0.0f) {
            return new sua(qgl.g(0L, j));
        }
        b1d b1dVarG = qgl.g(0L, j);
        eh7 eh7Var2 = eh7.q;
        float f5 = eh7Var == eh7Var2 ? fH : fH2;
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f5)) & 4294967295L) | (((long) Float.floatToRawIntBits(f5)) << 32);
        if (eh7Var == eh7Var2) {
            fH = fH2;
        }
        long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(fH)) << 32) | (((long) Float.floatToRawIntBits(fH)) & 4294967295L);
        float f6 = eh7Var == eh7Var2 ? fH3 : fH4;
        long jFloatToRawIntBits3 = (((long) Float.floatToRawIntBits(f6)) << 32) | (((long) Float.floatToRawIntBits(f6)) & 4294967295L);
        if (eh7Var != eh7Var2) {
            fH4 = fH3;
        }
        return new tua(ayc.i(b1dVarG, jFloatToRawIntBits, jFloatToRawIntBits2, jFloatToRawIntBits3, (((long) Float.floatToRawIntBits(fH4)) << 32) | (((long) Float.floatToRawIntBits(fH4)) & 4294967295L)));
    }

    public final Object c(float f, Object obj) {
        if (e77.i(obj, qt.e) || obj == null) {
            jhd jhdVar = khd.a;
            glc glcVar = new glc();
            obj = new jhd(glcVar, glcVar, glcVar, glcVar);
        }
        if (!(obj instanceof jhd)) {
            return null;
        }
        jhd jhdVar2 = (jhd) obj;
        jhd jhdVar3 = khd.a;
        return new jhd(new nca(this.a, jhdVar2.a, f), new nca(this.b, jhdVar2.b, f), new nca(this.c, jhdVar2.c, f), new nca(this.d, jhdVar2.d, f));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jhd)) {
            return false;
        }
        jhd jhdVar = (jhd) obj;
        return e77.i(this.a, jhdVar.a) && e77.i(this.b, jhdVar.b) && e77.i(this.c, jhdVar.c) && e77.i(this.d, jhdVar.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "RoundedCornerShape(topStart = " + this.a + ", topEnd = " + this.b + ", bottomEnd = " + this.c + ", bottomStart = " + this.d + ")";
    }
}
