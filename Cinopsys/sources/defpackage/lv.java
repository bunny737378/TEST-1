package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class lv extends fu5 implements gt5 {
    public final /* synthetic */ pp7 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lv(pp7 pp7Var) {
        super(1, d77.class, "localToScreen", "startInput$localToScreen(Landroidx/compose/foundation/text/input/internal/LegacyPlatformTextInputServiceAdapter$LegacyPlatformTextInputNode;[F)V", 0);
        this.z = pp7Var;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        float[] fArr = ((vl8) obj).a;
        dh7 dh7Var = (dh7) this.z.J.getValue();
        if (dh7Var != null) {
            if (!dh7Var.w()) {
                dh7Var = null;
            }
            if (dh7Var != null) {
                dh7Var.r(fArr);
            }
        }
        return woi.a;
    }
}
