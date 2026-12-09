package defpackage;

import java.io.EOFException;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public final class b96 extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public final /* synthetic */ int x;
    public /* synthetic */ Object y;
    public final /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b96(Object obj, int i, Object obj2, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = obj;
        this.x = i;
        this.z = obj2;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) throws Exception {
        byte b = this.w;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                ((b96) v((ja3) obj2, (hc3) obj)).x(woiVar);
                return woiVar;
            case 1:
                return ((b96) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 2:
                ((b96) v((ja3) obj2, (hc3) obj)).x(woiVar);
                return woiVar;
            case 3:
                return ((b96) v((ja3) obj2, (hc3) obj)).x(woiVar);
            default:
                ((b96) v((ja3) obj2, (t3a) obj)).x(woiVar);
                return woiVar;
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        int i = this.x;
        Object obj2 = this.z;
        switch (b) {
            case 0:
                return new b96((c96) this.y, this.x, (et5) obj2, ja3Var, (byte) 0);
            case 1:
                b96 b96Var = new b96(i, (mv9) obj2, ja3Var);
                b96Var.y = obj;
                return b96Var;
            case 2:
                b96 b96Var2 = new b96((zxc) obj2, i, ja3Var, (byte) 2);
                b96Var2.y = obj;
                return b96Var2;
            case 3:
                return new b96((g4d) this.y, this.x, (r4d) obj2, ja3Var, (byte) 3);
            default:
                b96 b96Var3 = new b96((u7k) obj2, i, ja3Var, (byte) 4);
                b96Var3.y = obj;
                return b96Var3;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Exception {
        n0a n0aVar;
        switch (this.w) {
            case 0:
                d26.N(obj);
                c96 c96Var = (c96) this.y;
                if (c96Var.F && c96Var.m0 == this.x) {
                    ((et5) this.z).b();
                }
                return woi.a;
            case 1:
                bjd bjdVar = (bjd) this.y;
                d26.N(obj);
                jjd jjdVarF0 = bjdVar.f0("SELECT * FROM movies WHERE tmdb_id = ? LIMIT 1");
                try {
                    jjdVarF0.e(1, this.x);
                    int iP = dtk.p(jjdVarF0, "id");
                    int iP2 = dtk.p(jjdVarF0, "backend_id");
                    int iP3 = dtk.p(jjdVarF0, "tmdb_id");
                    int iP4 = dtk.p(jjdVarF0, "imdb_id");
                    int iP5 = dtk.p(jjdVarF0, "slug");
                    int iP6 = dtk.p(jjdVarF0, "title");
                    int iP7 = dtk.p(jjdVarF0, "year");
                    int iP8 = dtk.p(jjdVarF0, "watch_state");
                    int iP9 = dtk.p(jjdVarF0, "user_rating");
                    int iP10 = dtk.p(jjdVarF0, "user_rating_precise");
                    int iP11 = dtk.p(jjdVarF0, "watched_at");
                    int iP12 = dtk.p(jjdVarF0, "watchlisted_at");
                    int iP13 = dtk.p(jjdVarF0, "rated_at");
                    int iP14 = dtk.p(jjdVarF0, "updated_at");
                    int iP15 = dtk.p(jjdVarF0, "runtime");
                    int iP16 = dtk.p(jjdVarF0, "rating");
                    int iP17 = dtk.p(jjdVarF0, "release_date");
                    int iP18 = dtk.p(jjdVarF0, "metadata_refreshed_at");
                    int iP19 = dtk.p(jjdVarF0, "plays");
                    int iP20 = dtk.p(jjdVarF0, "watchlist_remote_confirmed");
                    int iP21 = dtk.p(jjdVarF0, "rating_remote_confirmed");
                    if (jjdVarF0.Z()) {
                        long j = jjdVarF0.getLong(iP);
                        String strL = jjdVarF0.L(iP2);
                        Integer num = jjdVarF0.isNull(iP3) ? null : new Integer((int) jjdVarF0.getLong(iP3));
                        String strL2 = jjdVarF0.isNull(iP4) ? null : jjdVarF0.L(iP4);
                        String strL3 = jjdVarF0.isNull(iP5) ? null : jjdVarF0.L(iP5);
                        String strL4 = jjdVarF0.L(iP6);
                        Integer num2 = jjdVarF0.isNull(iP7) ? null : new Integer((int) jjdVarF0.getLong(iP7));
                        String strL5 = jjdVarF0.L(iP8);
                        hi2 hi2Var = ((mv9) this.z).c;
                        n0aVar = new n0a(j, strL, num, strL2, strL3, strL4, num2, hi2.r(strL5), jjdVarF0.isNull(iP9) ? null : new Integer((int) jjdVarF0.getLong(iP9)), jjdVarF0.isNull(iP10) ? null : new Double(jjdVarF0.getDouble(iP10)), jjdVarF0.isNull(iP11) ? null : jjdVarF0.L(iP11), jjdVarF0.isNull(iP12) ? null : jjdVarF0.L(iP12), jjdVarF0.isNull(iP13) ? null : jjdVarF0.L(iP13), jjdVarF0.getLong(iP14), jjdVarF0.isNull(iP15) ? null : new Integer((int) jjdVarF0.getLong(iP15)), jjdVarF0.isNull(iP16) ? null : new Double(jjdVarF0.getDouble(iP16)), jjdVarF0.isNull(iP17) ? null : jjdVarF0.L(iP17), jjdVarF0.isNull(iP18) ? null : new Long(jjdVarF0.getLong(iP18)), (int) jjdVarF0.getLong(iP19), ((int) jjdVarF0.getLong(iP20)) != 0, ((int) jjdVarF0.getLong(iP21)) != 0);
                    } else {
                        n0aVar = null;
                    }
                    return n0aVar;
                } finally {
                    jjdVarF0.close();
                }
            case 2:
                zxc zxcVar = (zxc) this.z;
                ep1 ep1Var = zxcVar.c;
                hc3 hc3Var = (hc3) this.y;
                d26.N(obj);
                long jU = 0;
                while (ep1Var.u < this.x && jU >= 0) {
                    ick.O(hc3Var.i());
                    try {
                        jU = zxcVar.b.u(ep1Var, Long.MAX_VALUE);
                    } catch (EOFException unused) {
                        jU = -1;
                    } catch (IOException e) {
                        Throwable thB = zxcVar.b();
                        if (thB == null) {
                            throw e;
                        }
                        throw thB;
                    }
                }
                if (jU == -1) {
                    zxcVar.c();
                    Throwable thB2 = zxcVar.b();
                    if (thB2 != null) {
                        throw thB2;
                    }
                }
                return woi.a;
            case 3:
                d26.N(obj);
                try {
                    g4d g4dVar = (g4d) this.y;
                    Object obj2 = g4dVar.o;
                    int i = this.x;
                    r4d r4dVar = (r4d) this.z;
                    synchronized (obj2) {
                        if (g4dVar.n.get() != i) {
                            woi woiVar = woi.a;
                            ((g4d) this.y).k(this.x);
                            return woiVar;
                        }
                        g4dVar.h(null, r4dVar, null, null);
                        ((g4d) this.y).k(this.x);
                        return woi.a;
                    }
                } catch (Throwable th) {
                    g4d g4dVar2 = (g4d) this.y;
                    int i2 = this.x;
                    int i3 = g4d.x;
                    g4dVar2.k(i2);
                    throw th;
                }
            default:
                t3a t3aVar = (t3a) this.y;
                d26.N(obj);
                int i4 = this.x;
                t3aVar.d(new qpb(u7k.c(i4, "transparency")));
                t3aVar.d(new qpb(u7k.c(i4, "show_label")));
                t3aVar.d(new qpb(u7k.c(i4, "calendar_mode")));
                t3aVar.d(new qpb(u7k.c(i4, "last_layout_id")));
                return woi.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b96(Object obj, int i, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.z = obj;
        this.x = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b96(int i, mv9 mv9Var, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 1;
        this.x = i;
        this.z = mv9Var;
    }
}
