package defpackage;

import android.content.res.Resources;
import com.cinopsys.movieshows.R;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class y6g implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Resources t;

    public /* synthetic */ y6g(Resources resources, byte b) {
        this.q = b;
        this.t = resources;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        Resources resources = this.t;
        Long l = (Long) obj;
        switch (b) {
            case 0:
                int iLongValue = (int) l.longValue();
                return resources.getQuantityString(R.plurals.stats_duration_days, iLongValue, Integer.valueOf(iLongValue));
            default:
                int iLongValue2 = (int) l.longValue();
                gu3 gu3Var = gu3.a;
                int i = iLongValue2 / 1440;
                int i2 = (iLongValue2 % 1440) / 60;
                int i3 = iLongValue2 % 60;
                List listO = bn1.O(new k3b(Integer.valueOf(i), Integer.valueOf(R.string.stats_duration_days_short)), new k3b(Integer.valueOf(i2), Integer.valueOf(R.string.stats_duration_hours_short)));
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : listO) {
                    if (((Number) ((k3b) obj2).q).intValue() > 0) {
                        arrayList.add(obj2);
                    }
                }
                ArrayList arrayList2 = new ArrayList(rl2.t0(arrayList, 10));
                int size = arrayList.size();
                int i4 = 0;
                while (i4 < size) {
                    Object obj3 = arrayList.get(i4);
                    i4++;
                    k3b k3bVar = (k3b) obj3;
                    arrayList2.add(resources.getString(((Number) k3bVar.t).intValue(), Integer.valueOf(((Number) k3bVar.q).intValue())));
                }
                String strR0 = ql2.R0(ql2.q1(ql2.f1(arrayList2, (i3 > 0 || arrayList2.isEmpty()) ? bn1.N(resources.getString(R.string.stats_duration_minutes_short, Integer.valueOf(i3))) : mp4.q), 2), " ", null, null, null, 62);
                z1d z1dVar = x7g.a;
                String strReplace = strR0.replace(' ', (char) 160);
                strReplace.getClass();
                return strReplace;
        }
    }
}
