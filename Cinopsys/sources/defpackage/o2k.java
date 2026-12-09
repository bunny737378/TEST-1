package defpackage;

import j$.time.format.DateTimeFormatterBuilder;
import j$.time.format.SignStyle;
import j$.time.temporal.ChronoField;
import java.lang.annotation.Annotation;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class o2k implements et5 {
    public final /* synthetic */ byte q;

    @Override // defpackage.et5
    public final Object b() {
        switch (this.q) {
            case 0:
                return new le0(y47.a);
            case 1:
                return new le0(ocg.a);
            case 2:
                return new le0(caj.a);
            case 3:
                return new le0(jzj.a);
            case 4:
                return new le0(ocg.a);
            case 5:
                return new le0(ocg.a);
            case 6:
                ocg ocgVar = ocg.a;
                return new aw7(ocgVar, rn3.C(ocgVar));
            case 7:
                return new le0(t6k.a);
            case 8:
                return new le0(t6k.a);
            case 9:
                return new le0(t6k.a);
            case 10:
                return new le0(t6k.a);
            case 11:
                return new le0(t6k.a);
            case 12:
                return new le0(a7k.a);
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                return new le0(p6k.a);
            case 14:
                throw new IllegalStateException("Expedited WorkRequests require a Worker to provide an implementation for `getForegroundInfo()`");
            case 15:
                return new aw7(md8.a, new aw7(be8.a, zd8.Companion.serializer()));
            case 16:
                return new aw7(ocg.a, ab7.a);
            case 17:
                return new le0(nek.a);
            case 18:
                return new aw7(ocg.a, ab7.a);
            case 19:
                return new aw7(ocg.a, cfk.f);
            case 20:
                return new le0(sek.a);
            case 21:
                return new xs4("com.revenuecat.purchases.common.workflows.WorkflowTriggerAction.Unknown", afk.INSTANCE, new Annotation[0]);
            case 22:
                return zek.Companion.serializer();
            case 23:
                return vek.Companion.serializer();
            case 24:
                jgk jgkVar = new jgk(new vc0((byte) 0));
                nt3.i(jgkVar);
                sy1.B(jgkVar, '-');
                nt3.k(jgkVar);
                return new gt3(jgkVar.build(), (byte) 1);
            default:
                return new DateTimeFormatterBuilder().parseCaseInsensitive().appendValue(ChronoField.YEAR, 4, 10, SignStyle.EXCEEDS_PAD).appendLiteral('-').appendValue(ChronoField.MONTH_OF_YEAR, 2).toFormatter();
        }
    }

    public /* synthetic */ o2k(byte b) {
        this.q = b;
    }
}
