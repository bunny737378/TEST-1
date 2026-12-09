package defpackage;

/* JADX INFO: loaded from: classes.dex */
final class k56 extends wr9 {
    public final og7 A;
    public final float q;
    public final float t;
    public final float u;
    public final float v;
    public final float w;
    public final long x;
    public final fje y;
    public final boolean z;

    public k56(float f, float f2, float f3, float f4, float f5, long j, fje fjeVar, boolean z, og7 og7Var) {
        this.q = f;
        this.t = f2;
        this.u = f3;
        this.v = f4;
        this.w = f5;
        this.x = j;
        this.y = fjeVar;
        this.z = z;
        this.A = og7Var;
    }

    @Override // defpackage.wr9
    public final rr9 b() {
        srf srfVar = new srf();
        srfVar.G = this.q;
        srfVar.H = this.t;
        srfVar.I = this.u;
        srfVar.J = this.v;
        srfVar.K = this.w;
        srfVar.L = 8.0f;
        srfVar.M = this.x;
        srfVar.N = this.y;
        srfVar.O = this.z;
        srfVar.P = -72057594037927936L;
        srfVar.Q = -72057594037927936L;
        srfVar.R = (byte) 3;
        srfVar.S = this.A;
        srfVar.T = new iqd((Object) srfVar, (byte) 8);
        return srfVar;
    }

    @Override // defpackage.wr9
    public final void d(rr9 rr9Var) {
        srf srfVar = (srf) rr9Var;
        srfVar.G = this.q;
        srfVar.H = this.t;
        srfVar.I = this.u;
        srfVar.J = this.v;
        srfVar.K = this.w;
        srfVar.L = 8.0f;
        srfVar.M = this.x;
        srfVar.N = this.y;
        srfVar.O = this.z;
        srfVar.P = -72057594037927936L;
        srfVar.Q = -72057594037927936L;
        srfVar.R = (byte) 3;
        srfVar.S = this.A;
        bf3.h0(srfVar, srfVar.T);
    }

    public final boolean equals(Object obj) {
        boolean zA = ili.a(-72057594037927936L, -72057594037927936L);
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k56)) {
            return false;
        }
        k56 k56Var = (k56) obj;
        return Float.compare(this.q, k56Var.q) == 0 && Float.compare(this.t, k56Var.t) == 0 && Float.compare(this.u, k56Var.u) == 0 && Float.compare(this.v, k56Var.v) == 0 && Float.compare(this.w, k56Var.w) == 0 && yfi.b(this.x, k56Var.x) && e77.i(this.y, k56Var.y) && this.z == k56Var.z && zA && zA && e77.i(this.A, k56Var.A);
    }

    public final int hashCode() {
        int iHashCode = (((((((Boolean.hashCode(this.z) + ((this.y.hashCode() + bjb.d((((Float.hashCode(this.w) + fk2.b(this.v, fk2.b(this.u, fk2.b(this.t, Float.hashCode(this.q) * 31, 31), 29791), 29791)) * 31) + 1090519040) * 31, 31, this.x)) * 31)) * 961) - 16777216) * 31) - 16777216) * 961) + 3) * 961;
        this.A.getClass();
        return iHashCode;
    }

    public final String toString() {
        String strC = yfi.c(this.x);
        String strI = wl2.i(-72057594037927936L);
        String strI2 = wl2.i(-72057594037927936L);
        String strE = dtk.E(3);
        StringBuilder sbT = cg5.t("GraphicsLayerElement(scaleX=", this.q, ", scaleY=", this.t, ", alpha=");
        tb2.z(sbT, this.u, ", translationX=0.0, translationY=0.0, shadowElevation=", this.v, ", rotationX=0.0, rotationY=0.0, rotationZ=");
        sbT.append(this.w);
        sbT.append(", cameraDistance=8.0, transformOrigin=");
        sbT.append(strC);
        sbT.append(", shape=");
        sbT.append(this.y);
        sbT.append(", clip=");
        sbT.append(this.z);
        sbT.append(", renderEffect=null, ambientShadowColor=");
        tb2.A(sbT, strI, ", spotShadowColor=", strI2, ", compositingStrategy=CompositingStrategy(value=0), blendMode=");
        sbT.append(strE);
        sbT.append(", colorFilter=null, outsets=");
        sbT.append(this.A);
        sbT.append(")");
        return sbT.toString();
    }
}
