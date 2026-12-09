package defpackage;

import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class h4l implements Runnable {
    public final /* synthetic */ byte q;
    public final /* synthetic */ vel t;
    public final /* synthetic */ w5l u;

    public /* synthetic */ h4l(w5l w5lVar, vel velVar, byte b) {
        this.q = b;
        this.t = velVar;
        this.u = w5lVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        byte b = this.q;
        vel velVar = this.t;
        w5l w5lVar = this.u;
        switch (b) {
            case 0:
                sbl sblVar = w5lVar.f;
                sblVar.X();
                sblVar.g().P();
                sblVar.n0();
                ual.p(velVar);
                String str = velVar.q;
                ual.m(str);
                if (((Boolean) z0l.f1.a(null)).booleanValue()) {
                    wzk wzkVar = sblVar.u;
                    sbl.W(wzkVar);
                    wzkVar.e0(str, velVar.Z);
                }
                if (sblVar.g0().j0(null, z0l.x0)) {
                    sblVar.e().getClass();
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    int iH0 = sblVar.g0().h0(null, z0l.r0);
                    sblVar.g0();
                    long jLongValue = jCurrentTimeMillis - ((Long) z0l.e.a(null)).longValue();
                    for (int i = 0; i < iH0 && sblVar.H(null, jLongValue); i++) {
                    }
                } else {
                    sblVar.g0();
                    long jIntValue = ((Integer) z0l.l.a(null)).intValue();
                    for (int i2 = 0; i2 < jIntValue && sblVar.H(str, 0L); i2++) {
                    }
                }
                boolean zJ0 = sblVar.g0().j0(str, z0l.M);
                ebl eblVar = sblVar.B;
                if (zJ0) {
                    eblVar.P();
                    if (eblVar.b0(str).c == g2l.w) {
                        sblVar.d().F.b("[sgtm] Going background, trigger client side upload. appId", str);
                        int iH1 = sblVar.g0().h0(str, z0l.r0);
                        for (int i3 = 0; i3 < iH1 && sblVar.H(str, 0L); i3++) {
                        }
                        sblVar.e().getClass();
                        sblVar.s(str, System.currentTimeMillis());
                    }
                    break;
                } else {
                    int iB = q8k.b(velVar.W);
                    eblVar.P();
                    if (iB == 2 && !ebl.e0(str)) {
                        c4l c4lVar = eblVar.t.q;
                        sbl.W(c4lVar);
                        s4l s4lVarL0 = c4lVar.l0(str);
                        if (s4lVarL0 != null && s4lVarL0.J() && !s4lVarL0.K().u().isEmpty()) {
                            sblVar.d().F.b("[sgtm] Going background, trigger client side upload. appId", str);
                            sblVar.e().getClass();
                            sblVar.s(str, System.currentTimeMillis());
                            break;
                        }
                    }
                }
                break;
            case 1:
                sbl sblVar2 = w5lVar.f;
                sblVar2.X();
                sblVar2.g().P();
                sblVar2.n0();
                ual.p(velVar);
                String str2 = velVar.q;
                ual.m(str2);
                if (((Boolean) z0l.f1.a(null)).booleanValue()) {
                    wzk wzkVar2 = sblVar2.u;
                    sbl.W(wzkVar2);
                    wzkVar2.e0(str2, velVar.Z);
                }
                break;
            case 2:
                sbl sblVar3 = w5lVar.f;
                sblVar3.X();
                if (sblVar3.R != null) {
                    ArrayList arrayList = new ArrayList();
                    sblVar3.S = arrayList;
                    arrayList.addAll(sblVar3.R);
                }
                wzk wzkVar3 = sblVar3.u;
                sbl.W(wzkVar3);
                f4l f4lVar = (f4l) wzkVar3.q;
                String str3 = velVar.q;
                ual.p(str3);
                ual.m(str3);
                wzkVar3.P();
                wzkVar3.b0();
                try {
                    SQLiteDatabase sQLiteDatabaseS0 = wzkVar3.S0();
                    String[] strArr = {str3};
                    int iDelete = sQLiteDatabaseS0.delete("apps", "app_id=?", strArr) + sQLiteDatabaseS0.delete("events", "app_id=?", strArr) + sQLiteDatabaseS0.delete("events_snapshot", "app_id=?", strArr) + sQLiteDatabaseS0.delete("user_attributes", "app_id=?", strArr) + sQLiteDatabaseS0.delete("conditional_properties", "app_id=?", strArr) + sQLiteDatabaseS0.delete("raw_events", "app_id=?", strArr) + sQLiteDatabaseS0.delete("raw_events_metadata", "app_id=?", strArr) + sQLiteDatabaseS0.delete("queue", "app_id=?", strArr) + sQLiteDatabaseS0.delete("audience_filter_values", "app_id=?", strArr) + sQLiteDatabaseS0.delete("main_event_params", "app_id=?", strArr) + sQLiteDatabaseS0.delete("default_event_params", "app_id=?", strArr) + sQLiteDatabaseS0.delete("trigger_uris", "app_id=?", strArr) + sQLiteDatabaseS0.delete("upload_queue", "app_id=?", strArr) + sQLiteDatabaseS0.delete("diagnostic_signals", "app_id=?", strArr);
                    if (iDelete > 0) {
                        k2l k2lVar = f4lVar.x;
                        f4l.m(k2lVar);
                        k2lVar.F.c(str3, Integer.valueOf(iDelete), "Reset analytics data. app, records");
                    }
                } catch (SQLiteException e) {
                    k2l k2lVar2 = f4lVar.x;
                    f4l.m(k2lVar2);
                    k2lVar2.x.c(k2l.d0(str3), e, "Error resetting analytics data. appId, error");
                }
                if (velVar.z) {
                    sblVar3.a0(velVar);
                }
                break;
            case 3:
                sbl sblVar4 = w5lVar.f;
                sblVar4.X();
                sblVar4.g().P();
                sblVar4.n0();
                ual.m(velVar.q);
                sblVar4.e0(velVar);
                break;
            case 4:
                sbl sblVar5 = w5lVar.f;
                sblVar5.X();
                sblVar5.g().P();
                sblVar5.n0();
                ual.m(velVar.q);
                sblVar5.o0(velVar);
                sblVar5.p0(velVar);
                break;
            case 5:
                sbl sblVar6 = w5lVar.f;
                sblVar6.X();
                sblVar6.a0(velVar);
                break;
            case 6:
                sbl sblVar7 = w5lVar.f;
                sblVar7.X();
                sblVar7.p0(velVar);
                break;
            default:
                sbl sblVar8 = w5lVar.f;
                sblVar8.X();
                sblVar8.o0(velVar);
                break;
        }
    }
}
