package defpackage;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.Context;
import android.os.Build;
import androidx.work.impl.WorkDatabase;
import java.util.ArrayList;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class p5h implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;

    public /* synthetic */ p5h(Object obj, byte b) {
        this.q = b;
        this.t = obj;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        woi woiVar = woi.a;
        int i = 0;
        Object obj = this.t;
        switch (b) {
            case 0:
                r5h r5hVar = (r5h) obj;
                r5hVar.R = null;
                leg.v0(r5hVar);
                bf3.L(r5hVar);
                leg.u0(r5hVar);
                return Boolean.TRUE;
            case 1:
                ArrayList arrayList = (ArrayList) obj;
                if (arrayList.isEmpty()) {
                    return mp4.q;
                }
                if (((CharSequence) ql2.K0(arrayList)).length() == 0 && arrayList.size() > 1) {
                    i = 1;
                }
                return arrayList.subList(i, ((CharSequence) ql2.S0(arrayList)).length() == 0 ? arrayList.size() - 1 : arrayList.size());
            case 2:
                String str = ((psi) obj).v;
                int iT0 = xcg.T0(str, '?', 0, 6) + 1;
                if (iT0 == 0) {
                    return "";
                }
                int iT1 = xcg.T0(str, '#', iT0, 4);
                return iT1 == -1 ? str.substring(iT0) : str.substring(iT0, iT1);
            case 3:
                c0j c0jVar = (c0j) obj;
                uzi uziVar = c0jVar.a;
                if (uziVar == null) {
                    return new b0j();
                }
                Long l = c0jVar.b;
                LinkedHashMap linkedHashMap = uziVar.a;
                Object b0jVar = linkedHashMap.get(l);
                if (b0jVar == null) {
                    b0jVar = new b0j();
                    linkedHashMap.put(l, b0jVar);
                }
                return (b0j) ((pzi) b0jVar);
            case 4:
                hr4.a((ubk) obj);
                return woiVar;
            default:
                gck gckVar = (gck) obj;
                WorkDatabase workDatabase = gckVar.c;
                Context context = gckVar.a;
                String str2 = svg.w;
                if (Build.VERSION.SDK_INT >= 34) {
                    y97.a(context).cancelAll();
                }
                JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
                ArrayList arrayListB = svg.b(context, jobScheduler);
                if (arrayListB != null && !arrayListB.isEmpty()) {
                    int size = arrayListB.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj2 = arrayListB.get(i2);
                        i2++;
                        svg.a(jobScheduler, ((JobInfo) obj2).getId());
                    }
                }
                ((Number) bki.P(workDatabase.w().a, false, true, new wwi((byte) 11))).intValue();
                pod.b(gckVar.b, workDatabase, gckVar.e);
                return woiVar;
        }
    }
}
