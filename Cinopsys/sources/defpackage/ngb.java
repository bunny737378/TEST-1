package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ngb implements et5 {
    public final /* synthetic */ byte q;

    public /* synthetic */ ngb(byte b) {
        this.q = b;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
                return woiVar;
            case 9:
                ay3 ay3Var = xc4.a;
                return gx3.u;
            case 10:
                return null;
            case 11:
                return new le0(rlb.a);
            case 12:
                return new le0(olb.a);
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                return new le0(ynb.a);
            case 14:
                return new le0(ynb.a);
            case 15:
                return new le0(ynb.a);
            case 16:
                return new le0(ynb.a);
            case 17:
                return new le0(hg8.a);
            case 18:
                return new le0(nob.a);
            case 19:
                return new le0(snb.a);
            case 20:
                kob[] kobVarArrValues = kob.values();
                kobVarArrValues.getClass();
                return new xs4("com.revenuecat.purchases.PostReceiptInitiationSource", (Enum[]) kobVarArrValues);
            case 21:
                return new le0(snb.a);
            case 22:
                return new le0(qob.a);
            case 23:
                return tl8.B(Boolean.FALSE);
            case 24:
                return c1e.Companion.serializer();
            case 25:
                return wh9.Companion.serializer();
            case 26:
                return tl8.B(Boolean.FALSE);
            case 27:
                return Float.valueOf(1.0f);
            case 28:
                return tl8.B(null);
            default:
                return new c4b(0);
        }
    }
}
