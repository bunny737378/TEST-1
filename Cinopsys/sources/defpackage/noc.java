package defpackage;

import java.lang.annotation.Annotation;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class noc implements et5 {
    public final /* synthetic */ byte q;

    public /* synthetic */ noc(byte b) {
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
                return woiVar;
            case 5:
                lrc[] lrcVarArrValues = lrc.values();
                lrcVarArrValues.getClass();
                return new xs4("com.cinopsys.movieshows.ui.screens.profile.ratings.RatedMediaFilter", (Enum[]) lrcVarArrValues);
            case 6:
                return lrc.Companion.serializer();
            case 7:
                return new aw7(ocg.a, y47.a);
            case 8:
                return new le0(ocg.a);
            case 9:
                return new le0(vqb.a);
            case 10:
                ocg ocgVar = ocg.a;
                return new le0(new aw7(ocgVar, rn3.C(ocgVar)));
            case 11:
                return null;
            case 12:
                return new le0(ocg.a);
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                return new le0(ocg.a);
            case 14:
                return new le0(ocg.a);
            case 15:
                return new aw7(ocg.a, k33.a);
            case 16:
                return tl8.B(Boolean.FALSE);
            case 17:
                return tl8.B(Boolean.FALSE);
            case 18:
                return new le0(hg8.a);
            case 19:
                return new le0(hg8.a);
            case 20:
                return tl8.B(Boolean.FALSE);
            case 21:
                return t5h.d;
            case 22:
                return bn1.O(ved.d, xed.d, cfd.d, zed.d, afd.d, bfd.d, wed.d);
            case 23:
                return gfd.i;
            case 24:
                return new ifd();
            case 25:
                return woiVar;
            case 26:
                return new do7(0, 0);
            case 27:
                return "";
            case 28:
                return bf3.n("com.cinopsys.movieshows.ui.screens.profile.SeeAllContentType", c1e.values(), new String[]{"MOST_WATCHED_SHOWS", "MOST_WATCHED_MOVIES", null, null, null, null, null, null, null, null, null}, new Annotation[][]{null, null, null, null, null, null, null, null, null, null, null});
            default:
                return new ml7(0, 0);
        }
    }
}
