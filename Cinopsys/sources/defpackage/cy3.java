package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class cy3 implements hqd {
    public final /* synthetic */ dy3 a;

    public cy3(dy3 dy3Var) {
        this.a = dy3Var;
    }

    @Override // defpackage.hqd
    public final float a(float f) {
        if (Float.isNaN(f)) {
            return 0.0f;
        }
        dy3 dy3Var = this.a;
        float fFloatValue = ((Number) dy3Var.a.j(Float.valueOf(f))).floatValue();
        dy3Var.e.setValue(Boolean.valueOf(fFloatValue > 0.0f));
        dy3Var.f.setValue(Boolean.valueOf(fFloatValue < 0.0f));
        return fFloatValue;
    }
}
