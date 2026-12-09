package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class r9 implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ yz t;

    public /* synthetic */ r9(yz yzVar, byte b) {
        this.q = b;
        this.t = yzVar;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00cf  */
    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        boolean z = false;
        yz yzVar = this.t;
        switch (b) {
            case 0:
                return Float.valueOf(((Number) yzVar.d()).floatValue());
            case 1:
                return Float.valueOf(zsk.t(((Number) yzVar.d()).floatValue() / 0.54f, 0.0f, 1.0f));
            case 2:
                return Float.valueOf(zsk.t((((Number) yzVar.d()).floatValue() - 0.54f) / 0.45999998f, 0.0f, 1.0f));
            case 3:
                return Float.valueOf(((Number) yzVar.d()).floatValue());
            case 4:
                return Float.valueOf(((Number) yzVar.d()).floatValue());
            case 5:
                return Integer.valueOf(r01.i(((Number) yzVar.d()).floatValue()));
            case 6:
                return Float.valueOf(((Number) yzVar.d()).floatValue());
            case 7:
                return Float.valueOf(((Number) yzVar.d()).floatValue());
            case 8:
                if (((Number) yzVar.d()).floatValue() > 0.0f) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 9:
                if (((Number) yzVar.d()).floatValue() > 0.0f) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 10:
                return Float.valueOf(tne.h(0, ((Number) yzVar.d()).floatValue()));
            case 11:
                return Float.valueOf(tne.h(1, ((Number) yzVar.d()).floatValue()));
            case 12:
                return Float.valueOf(tne.h(2, ((Number) yzVar.d()).floatValue()));
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                return Float.valueOf(((Number) yzVar.d()).floatValue());
            case 14:
                return Float.valueOf(((Number) yzVar.d()).floatValue());
            case 15:
                return Float.valueOf(((Number) yzVar.d()).floatValue());
            case 16:
                return Float.valueOf(((Number) yzVar.d()).floatValue());
            case 17:
                return Float.valueOf(((Number) yzVar.d()).floatValue());
            case 18:
                return Float.valueOf(((Number) yzVar.d()).floatValue());
            default:
                return Float.valueOf(((Number) yzVar.d()).floatValue());
        }
    }
}
