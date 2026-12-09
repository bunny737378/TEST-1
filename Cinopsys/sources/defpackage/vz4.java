package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final class vz4 {
    public static final UUID i;
    public static final hb7 j;
    public final gy0 a;
    public final gy0 b;
    public final sc4 c;
    public final zjc d;
    public final qqc e;
    public final AtomicBoolean f;
    public boolean g;
    public boolean h;

    static {
        UUID uuidRandomUUID = UUID.randomUUID();
        uuidRandomUUID.getClass();
        i = uuidRandomUUID;
        j = dtk.b(new qz4((byte) 0));
    }

    public vz4(gy0 gy0Var, gy0 gy0Var2, it6 it6Var, sc4 sc4Var, zjc zjcVar) {
        xw2 xw2Var = uk4.t;
        qqc qqcVar = new qqc(bki.d0(60, yk4.SECONDS));
        i.getClass();
        it6Var.getClass();
        this.a = gy0Var;
        this.b = gy0Var2;
        this.c = sc4Var;
        this.d = zjcVar;
        this.e = qqcVar;
        this.f = new AtomicBoolean(false);
    }

    public static void a(vz4 vz4Var, et5 et5Var) {
        vz4Var.c.a(new qs(et5Var, (byte) 4), lz3.NONE);
    }

    public final void b(final int i2, final lz3 lz3Var) {
        AtomicBoolean atomicBoolean = this.f;
        int i3 = 0;
        if (i2 > 10) {
            se8 se8Var = se8.VERBOSE;
            if (m23.a.compareTo(se8Var) <= 0) {
                Log.v("[Purchases] - " + se8Var.name(), "Reached maximum number of flush batches (10). Stopping flush.");
            }
            atomicBoolean.set(false);
            c();
            return;
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        o1d o1dVar = new o1d();
        o1dVar.q = mp4.q;
        this.b.E(new sz4(o1dVar, (byte) 1));
        final List list = (List) o1dVar.q;
        List listI0 = ql2.I0(list);
        ArrayList arrayList = (ArrayList) listI0;
        boolean zIsEmpty = arrayList.isEmpty();
        se8 se8Var2 = se8.VERBOSE;
        if (zIsEmpty) {
            if (m23.a.compareTo(se8Var2) <= 0) {
                Log.v("[Purchases] - " + se8Var2.name(), "No new events to sync.");
            }
            atomicBoolean.set(false);
            c();
            return;
        }
        if (m23.a.compareTo(se8Var2) <= 0) {
            String strL = bjb.l(se8Var2, new StringBuilder("[Purchases] - "));
            StringBuilder sbT = lra.t(i2, "New event flush (batch ", "): posting ");
            sbT.append(arrayList.size());
            sbT.append(" events.");
            Log.v(strL, sbT.toString());
        }
        ArrayList arrayList2 = new ArrayList(rl2.t0(listI0, 10));
        int size = arrayList.size();
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            arrayList2.add(h8e.V((h01) obj));
        }
        this.d.n(new yz4(arrayList2), lz3Var, new et5(i2, jCurrentTimeMillis, list, lz3Var) { // from class: tz4
            public final /* synthetic */ int t;
            public final /* synthetic */ List u;
            public final /* synthetic */ lz3 v;

            {
                this.u = list;
                this.v = lz3Var;
            }

            @Override // defpackage.et5
            public final Object b() {
                se8 se8Var3 = se8.VERBOSE;
                int iCompareTo = m23.a.compareTo(se8Var3);
                int i4 = this.t;
                if (iCompareTo <= 0) {
                    Log.v(bjb.l(se8Var3, new StringBuilder("[Purchases] - ")), "New event flush (batch " + i4 + "): success.");
                }
                vz4 vz4Var = this.q;
                vz4.a(vz4Var, new rz4((Object) vz4Var, i4, (Object) this.u, (Object) this.v, (byte) 0));
                return woi.a;
            }
        }, new yy2((Object) this, i2, (Object) list, (byte) 3));
    }

    public final void c() {
        if (this.g) {
            this.g = false;
            qqc qqcVar = this.e;
            synchronized (qqcVar) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                int i2 = (qqcVar.d + 1) % qqcVar.b;
                long j2 = qqcVar.c[i2];
                if (j2 != 0 && jCurrentTimeMillis - j2 <= uk4.d(qqcVar.a)) {
                    se8 se8Var = se8.DEBUG;
                    if (m23.a.compareTo(se8Var) <= 0) {
                        q8k.i(se8Var, new StringBuilder("[Purchases] - "), "Priority flush rate limited. Skipping.");
                        return;
                    }
                    return;
                }
                qqcVar.c[qqcVar.d] = jCurrentTimeMillis;
                qqcVar.d = i2;
                boolean andSet = this.f.getAndSet(true);
                se8 se8Var2 = se8.DEBUG;
                if (andSet) {
                    if (m23.a.compareTo(se8Var2) <= 0) {
                        q8k.i(se8Var2, new StringBuilder("[Purchases] - "), "Flush in progress. Queuing priority flush.");
                    }
                    this.g = true;
                } else {
                    if (m23.a.compareTo(se8Var2) <= 0) {
                        q8k.i(se8Var2, new StringBuilder("[Purchases] - "), "Starting priority flush.");
                    }
                    b(1, lz3.NONE);
                }
            }
        }
    }
}
