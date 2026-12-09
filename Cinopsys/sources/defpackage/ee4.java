package defpackage;

import android.os.Handler;
import android.os.Looper;
import com.cinopsys.movieshows.R;
import java.lang.annotation.Annotation;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ee4 implements et5 {
    public final /* synthetic */ byte q;

    public /* synthetic */ ee4(byte b) {
        this.q = b;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                return Float.valueOf(1.0f);
            case 1:
            case 2:
            case 3:
                return woiVar;
            case 4:
                return new Handler(Looper.getMainLooper());
            case 5:
                return tl8.B(null);
            case 6:
                return woiVar;
            case 7:
                return Boolean.TRUE;
            case 8:
                return tl8.B(Boolean.FALSE);
            case 9:
                return tl8.B(Boolean.FALSE);
            case 10:
                return new le0(fy0.Companion.serializer());
            case 11:
                d15[] d15VarArrValues = d15.values();
                d15VarArrValues.getClass();
                return new xs4("com.revenuecat.purchases.paywalls.events.ExitOfferType", (Enum[]) d15VarArrValues);
            case 12:
                return new xs4("fallback_header", l35.INSTANCE, new Annotation[0]);
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                return wh9.Companion.serializer();
            case 14:
                return new le0(hg8.a);
            case 15:
                return new le0(hg8.a);
            case 16:
                return new ml7(0, 0);
            case 17:
                return new wj2();
            case 18:
                return new le0(z95.a);
            case 19:
                return new le0(ocg.a);
            case 20:
                return null;
            case 21:
                ocg ocgVar = ocg.a;
                return new aw7(ocgVar, ocgVar);
            case 22:
                return new le0(ocg.a);
            case 23:
                return new le0(ocg.a);
            case 24:
                gu3 gu3Var = gu3.a;
                int iE = gu3.e();
                int i = iE - (iE % 10);
                pw7 pw7VarW = bn1.w();
                pw7VarW.add(new v47(R.string.filter_preset_any, null, null));
                pw7VarW.add(new v47(R.string.filter_year_plus, Integer.valueOf(iE), new u47(iE, iE + 2, 1)));
                pw7VarW.add(new v47(R.string.filter_year_decade, Integer.valueOf(i), new u47(i, i + 9, 1)));
                while (true) {
                    i -= 10;
                    if (i < 1980) {
                        pw7VarW.add(new v47(R.string.older, null, new u47(1920, 1979, 1)));
                        return bn1.n(pw7VarW);
                    }
                    pw7VarW.add(new v47(R.string.filter_year_decade, Integer.valueOf(i >= 2000 ? i : i % 100), new u47(i, i + 9, 1)));
                }
                break;
            case 25:
                gu3 gu3Var2 = gu3.a;
                int iE2 = gu3.e();
                pw7 pw7VarW2 = bn1.w();
                pw7VarW2.add(new v47(R.string.filter_preset_any, null, null));
                int i2 = iE2 + 2;
                if (iE2 <= i2) {
                    while (true) {
                        pw7VarW2.add(new v47(R.string.filter_year_plain, Integer.valueOf(iE2), new u47(iE2, iE2, 1)));
                        if (iE2 != i2) {
                            iE2++;
                        }
                    }
                }
                return bn1.n(pw7VarW2);
            case 26:
                return Boolean.FALSE;
            case 27:
                return woiVar;
            case 28:
                return tl8.B("");
            default:
                return tl8.B(Boolean.FALSE);
        }
    }
}
