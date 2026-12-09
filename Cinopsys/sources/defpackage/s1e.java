package defpackage;

import androidx.glance.session.SessionWorker;
import java.lang.annotation.Annotation;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class s1e implements et5 {
    public final /* synthetic */ byte q;

    public /* synthetic */ s1e(SessionWorker sessionWorker) {
        this.q = (byte) 3;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                return new do7(0, 0);
            case 1:
                return woiVar;
            case 2:
                return new le0(ocg.a);
            case 3:
                return ick.i();
            case 4:
                return new aw7(ocg.a, ab7.a);
            case 5:
                throw new IllegalStateException("Use Trakt for metadata renders only in the Integrations category");
            case 6:
                throw new IllegalStateException("Previous backup rows render only on Sync & Backup");
            case 7:
                return tl8.B(Boolean.FALSE);
            case 8:
                return tl8.B("");
            case 9:
                return tl8.B(Boolean.FALSE);
            case 10:
                return new do7(0, 0);
            case 11:
                return new xs4("com.revenuecat.purchases.paywalls.components.properties.Shape.Pill", aje.INSTANCE, new Annotation[0]);
            case 12:
                return dje.Companion.serializer();
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                return aje.INSTANCE.serializer();
            case 14:
                return woiVar;
            case 15:
                return tl8.B(boe.q);
            case 16:
                return tl8.B(Boolean.FALSE);
            case 17:
                mz1[] mz1VarArrValues = mz1.values();
                mz1VarArrValues.getClass();
                return new xs4("com.cinopsys.movieshows.feature.sharecard.CardRatingSource", (Enum[]) mz1VarArrValues);
            case 18:
            case 19:
                return null;
            case 20:
                return woiVar;
            case 21:
                return new le0(p3f.a);
            case 22:
                return new le0(p3f.a);
            case 23:
                return new le0(xef.a);
            case 24:
                return new le0(ref.a);
            case 25:
                return new le0(adf.a);
            case 26:
                return new le0(adf.a);
            case 27:
                return new le0(ncf.a);
            case 28:
                return new le0(jnf.a);
            default:
                return new le0(ocg.a);
        }
    }

    public /* synthetic */ s1e(byte b) {
        this.q = b;
    }
}
