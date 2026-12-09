package defpackage;

import java.lang.annotation.Annotation;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class neg implements et5 {
    public final /* synthetic */ byte q;

    public /* synthetic */ neg(byte b) {
        this.q = b;
    }

    @Override // defpackage.et5
    public final Object b() {
        switch (this.q) {
            case 0:
                return "the subscriber_dimensions topic";
            case 1:
                return y0b.Companion.serializer();
            case 2:
                return jcb.Companion.serializer();
            case 3:
                return tl8.B(Boolean.FALSE);
            case 4:
                return Float.valueOf(0.0f);
            case 5:
                return tl8.B(null);
            case 6:
                return tl8.B(Boolean.FALSE);
            case 7:
                return new le0(ynb.a);
            case 8:
                return new le0(ynb.a);
            case 9:
                return new le0(ynb.a);
            case 10:
                return new le0(ynb.a);
            case 11:
                return new xs4("tab_control", xvg.INSTANCE, new Annotation[0]);
            case 12:
                return mxg.Companion.serializer();
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                return new le0(cxg.a);
            case 14:
                return new bka(ny2.Companion.serializer(p5b.a));
            case 15:
                return new le0(f6g.a);
            case 16:
                return new bka(ny2.Companion.serializer(s5b.a));
            case 17:
            case 18:
                return null;
            case 19:
                return new r47(0L);
            case 20:
                return new r47(0L);
            case 21:
                return null;
            case 22:
                i9e[] i9eVarArr = new i9e[0];
                if (xcg.X0("kotlinx.datetime.TimeBased")) {
                    ds.i("Blank serial names are prohibited");
                    return null;
                }
                lg2 lg2Var = new lg2("kotlinx.datetime.TimeBased");
                hg8 hg8Var = hg8.a;
                lg2Var.a("nanoseconds", hg8.b, false);
                return new k9e("kotlinx.datetime.TimeBased", idg.E, lg2Var.c.size(), ze0.e1(i9eVarArr), lg2Var);
            case 23:
                return new le0(dbh.a);
            case 24:
                return new bka(ny2.Companion.serializer(v5b.a));
            case 25:
                return new bka(ny2.Companion.serializer(y5b.a));
            case 26:
                return Boolean.FALSE;
            case 27:
                return woi.a;
            case 28:
                return zdh.Companion.serializer();
            default:
                return q3j.Companion.serializer();
        }
    }
}
