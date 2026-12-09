package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class srf extends rr9 implements qh7, b8e {
    public float G;
    public float H;
    public float I;
    public float J;
    public float K;
    public float L;
    public long M;
    public fje N;
    public boolean O;
    public long P;
    public long Q;
    public byte R;
    public og7 S;
    public iqd T;

    @Override // defpackage.b8e
    public final void Y0(l8e l8eVar) {
        if (this.O) {
            j8e.t(l8eVar, this.N);
        }
    }

    @Override // defpackage.qh7
    public final xa9 c(ab9 ab9Var, sa9 sa9Var, long j) {
        lib libVarI = sa9Var.I(j);
        return ab9Var.a0(libVarI.q, libVarI.t, np4.q, new i2b(libVarI, this, (byte) 11));
    }

    @Override // defpackage.rr9
    public final boolean i1() {
        return false;
    }

    @Override // defpackage.b8e
    public final boolean o() {
        return false;
    }

    public final String toString() {
        float f = this.G;
        float f2 = this.H;
        float f3 = this.I;
        float f4 = this.J;
        float f5 = this.K;
        float f6 = this.L;
        String strC = yfi.c(this.M);
        fje fjeVar = this.N;
        boolean z = this.O;
        String strI = wl2.i(this.P);
        String strI2 = wl2.i(this.Q);
        String strE = dtk.E(this.R);
        og7 og7Var = this.S;
        StringBuilder sbT = cg5.t("SimpleGraphicsLayerModifier(scaleX=", f, ", scaleY=", f2, ", alpha = ");
        tb2.z(sbT, f3, ", translationX=0.0, translationY=0.0, shadowElevation=", f4, ", rotationX=0.0, rotationY=0.0, rotationZ=");
        tb2.z(sbT, f5, ", cameraDistance=", f6, ", transformOrigin=");
        sbT.append(strC);
        sbT.append(", shape=");
        sbT.append(fjeVar);
        sbT.append(", clip=");
        bjb.A(", renderEffect=null, ambientShadowColor=", strI, ", spotShadowColor=", sbT, z);
        tb2.A(sbT, strI2, ", compositingStrategy=CompositingStrategy(value=0), blendMode=", strE, ", colorFilter=nulloutsets=");
        sbT.append(og7Var);
        sbT.append(")");
        return sbT.toString();
    }
}
