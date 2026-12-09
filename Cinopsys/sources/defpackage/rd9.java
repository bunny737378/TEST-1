package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class rd9 implements sg5 {
    public final /* synthetic */ e4a q;
    public final /* synthetic */ float t;
    public final /* synthetic */ float u;

    public rd9(e4a e4aVar, float f, float f2) {
        this.q = e4aVar;
        this.t = f;
        this.u = f2;
    }

    @Override // defpackage.sg5
    public final Object m(Object obj, ja3 ja3Var) {
        float fFloatValue = ((Number) obj).floatValue();
        e4a e4aVar = this.q;
        boolean zBooleanValue = ((Boolean) e4aVar.getValue()).booleanValue();
        boolean z = false;
        float f = this.t;
        if (!zBooleanValue ? fFloatValue < f : fFloatValue < f + this.u) {
            z = true;
        }
        e4aVar.setValue(Boolean.valueOf(z));
        return woi.a;
    }
}
