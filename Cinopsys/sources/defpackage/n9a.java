package defpackage;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class n9a implements et5 {
    public final /* synthetic */ byte q;

    @Override // defpackage.et5
    public final Object b() {
        ArrayList arrayList = null;
        int i = 0;
        switch (this.q) {
            case 0:
                return hoi.a;
            case 1:
                return new xs4("com.cinopsys.movieshows.ui.navigation.NotesKey", sfa.INSTANCE, new Annotation[0]);
            case 2:
                return new hna(new gna());
            case 3:
                return ex1.a(new hna(new gna()));
            case 4:
                return new le0(ocg.a);
            case 5:
                return new bwa();
            case 6:
                return h8e.j();
            case 7:
                return new Handler(Looper.getMainLooper());
            case 8:
                return new le0(ocg.a);
            case 9:
                return new le0(ocg.a);
            case 10:
                return new aw7(ocg.a, k33.a);
            case 11:
                return null;
            case 12:
                return od5.a();
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                return new whc(new yz(Float.valueOf(0.0f), ick.i, (Object) null, 12));
            case 14:
                return msb.A;
            case 16:
                List listN1 = ql2.n1((List) x9e.a.getValue(), new uoa((byte) 9));
                arrayList = new ArrayList();
                int size = listN1.size();
                while (i < size) {
                    ((qna) listN1.get(i)).getClass();
                    arrayList.add(new k3b(new p9a(new n9a((byte) 3)), r1d.a(ksi.class)));
                    i++;
                }
            case 15:
                return arrayList;
            case 17:
                List listN2 = ql2.n1((List) x9e.b.getValue(), new uoa((byte) 10));
                ArrayList arrayList2 = new ArrayList();
                int size2 = listN2.size();
                while (i < size2) {
                    ((tw5) listN2.get(i)).getClass();
                    arrayList2.add(Build.VERSION.SDK_INT >= 28 ? new y00() : new rw5());
                    i++;
                }
                return arrayList2;
            case 18:
                return new xs4("com.cinopsys.movieshows.ui.navigation.ReorderActionsKey", f6d.INSTANCE, new Annotation[0]);
            case 19:
                return new xs4("com.cinopsys.movieshows.ui.navigation.ReorderDetailSectionsKey", o6d.INSTANCE, new Annotation[0]);
            case 20:
                return new xs4("com.cinopsys.movieshows.ui.navigation.ReorderProfileSectionsKey", e7d.INSTANCE, new Annotation[0]);
            case 21:
                return new xs4("com.cinopsys.movieshows.ui.navigation.ReorderProgressTabsKey", o7d.INSTANCE, new Annotation[0]);
            case 22:
                return new xs4("com.cinopsys.movieshows.ui.navigation.ReorderRatingSourcesKey", c8d.INSTANCE, new Annotation[0]);
            case 23:
                return s06.d;
            case 24:
                return (sjb) wid.i.getValue();
            case 25:
                return (sjb) wid.l.getValue();
            case 26:
                return (sjb) wid.m.getValue();
            case 27:
                return (sjb) wid.n.getValue();
            case 28:
                String strC = xe8.c(true, false);
                cvg cvgVar = zid.a;
                return new sjb(strC);
            default:
                String strQ = xe8.q(1);
                cvg cvgVar2 = zid.a;
                return new sjb(strQ);
        }
    }

    public /* synthetic */ n9a(byte b) {
        this.q = b;
    }
}
