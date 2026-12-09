package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class nk3 extends ojg implements ut5 {
    public final /* synthetic */ Object A;
    public final /* synthetic */ wh9 B;
    public final /* synthetic */ int C;
    public final /* synthetic */ Object D;
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;
    public final /* synthetic */ String y;
    public final /* synthetic */ long z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ nk3(byte b, int i, long j, ja3 ja3Var, qk3 qk3Var, wh9 wh9Var, String str, String str2) {
        super(2, ja3Var);
        this.w = b;
        this.y = str;
        this.z = j;
        this.A = qk3Var;
        this.B = wh9Var;
        this.C = i;
        this.D = str2;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) throws Exception {
        byte b = this.w;
        woi woiVar = woi.a;
        bjd bjdVar = (bjd) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                ((nk3) v(ja3Var, bjdVar)).x(woiVar);
                return woiVar;
            case 1:
                ((nk3) v(ja3Var, bjdVar)).x(woiVar);
                return woiVar;
            default:
                return ((nk3) v(ja3Var, bjdVar)).x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        Object obj2 = this.A;
        Object obj3 = this.D;
        switch (b) {
            case 0:
                nk3 nk3Var = new nk3((byte) 0, this.C, this.z, ja3Var, (qk3) obj2, this.B, this.y, (String) obj3);
                nk3Var.x = obj;
                return nk3Var;
            case 1:
                nk3 nk3Var2 = new nk3((byte) 1, this.C, this.z, ja3Var, (qk3) obj2, this.B, this.y, (String) obj3);
                nk3Var2.x = obj;
                return nk3Var2;
            default:
                wh9 wh9Var = this.B;
                long j = this.z;
                nk3 nk3Var3 = new nk3(this.y, (List) obj3, this.C, (qb9) obj2, wh9Var, j, ja3Var);
                nk3Var3.x = obj;
                return nk3Var3;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Exception {
        jjd jjdVar;
        byte b = this.w;
        woi woiVar = woi.a;
        long j = this.z;
        wh9 wh9Var = this.B;
        Object obj2 = this.D;
        String str = this.y;
        int i = 1;
        int i2 = this.C;
        bjd bjdVar = (bjd) this.x;
        switch (b) {
            case 0:
                d26.N(obj);
                jjd jjdVarF0 = bjdVar.f0("UPDATE custom_media_images SET custom_backdrop_url = ?, updated_at = ? WHERE media_type = ? AND tmdb_id = ? AND entity_backend_id = ?");
                try {
                    if (str == null) {
                        jjdVarF0.j(1);
                    } else {
                        jjdVarF0.A(1, str);
                    }
                    jjdVarF0.e(2, j);
                    jjdVarF0.A(3, hi2.j(wh9Var));
                    jjdVarF0.e(4, i2);
                    jjdVarF0.A(5, (String) obj2);
                    jjdVarF0.Z();
                    jjdVarF0.close();
                    return woiVar;
                } catch (Throwable th) {
                    jjdVarF0.close();
                    throw th;
                }
            case 1:
                d26.N(obj);
                jjd jjdVarF1 = bjdVar.f0("UPDATE custom_media_images SET custom_poster_url = ?, updated_at = ? WHERE media_type = ? AND tmdb_id = ? AND entity_backend_id = ?");
                try {
                    if (str == null) {
                        jjdVarF1.j(1);
                    } else {
                        jjdVarF1.A(1, str);
                    }
                    jjdVarF1.e(2, j);
                    jjdVarF1.A(3, hi2.j(wh9Var));
                    jjdVarF1.e(4, i2);
                    jjdVarF1.A(5, (String) obj2);
                    jjdVarF1.Z();
                    jjdVarF1.close();
                    return woiVar;
                } catch (Throwable th2) {
                    jjdVarF1.close();
                    throw th2;
                }
            default:
                d26.N(obj);
                jjd jjdVarF2 = bjdVar.f0(str);
                try {
                    Iterator it = ((List) obj2).iterator();
                    while (it.hasNext()) {
                        jjdVarF2.A(i, (String) it.next());
                        i++;
                    }
                    jjdVarF2.A(i2 + 1, wh9Var.name());
                    jjdVarF2.e(i2 + 2, j);
                    int iP = dtk.p(jjdVarF2, "id");
                    int iP2 = dtk.p(jjdVarF2, "backend_id");
                    int iP3 = dtk.p(jjdVarF2, "tmdb_id");
                    int iP4 = dtk.p(jjdVarF2, "imdb_id");
                    int iP5 = dtk.p(jjdVarF2, "tvdb_id");
                    int iP6 = dtk.p(jjdVarF2, "media_type");
                    int iP7 = dtk.p(jjdVarF2, "title");
                    int iP8 = dtk.p(jjdVarF2, "year");
                    int iP9 = dtk.p(jjdVarF2, "overview");
                    int iP10 = dtk.p(jjdVarF2, "network");
                    int iP11 = dtk.p(jjdVarF2, "release_date");
                    int iP12 = dtk.p(jjdVarF2, "first_aired");
                    int iP13 = dtk.p(jjdVarF2, "poster_url");
                    int iP14 = dtk.p(jjdVarF2, "fanart_url");
                    int iP15 = dtk.p(jjdVarF2, "runtime");
                    int iP16 = dtk.p(jjdVarF2, "genres");
                    int iP17 = dtk.p(jjdVarF2, "certification");
                    int iP18 = dtk.p(jjdVarF2, "poster_colors");
                    int iP19 = dtk.p(jjdVarF2, "cached_at");
                    int iP20 = dtk.p(jjdVarF2, "updated_at");
                    ArrayList arrayList = new ArrayList();
                    while (jjdVarF2.Z()) {
                        long j2 = jjdVarF2.getLong(iP);
                        String strL = jjdVarF2.L(iP2);
                        Integer num = jjdVarF2.isNull(iP3) ? null : new Integer((int) jjdVarF2.getLong(iP3));
                        String strL2 = jjdVarF2.isNull(iP4) ? null : jjdVarF2.L(iP4);
                        Integer num2 = jjdVarF2.isNull(iP5) ? null : new Integer((int) jjdVarF2.getLong(iP5));
                        wh9 wh9VarO = hi2.o(jjdVarF2.L(iP6));
                        String strL3 = jjdVarF2.isNull(iP7) ? null : jjdVarF2.L(iP7);
                        Integer num3 = jjdVarF2.isNull(iP8) ? null : new Integer((int) jjdVarF2.getLong(iP8));
                        String strL4 = jjdVarF2.isNull(iP9) ? null : jjdVarF2.L(iP9);
                        String strL5 = jjdVarF2.isNull(iP10) ? null : jjdVarF2.L(iP10);
                        String strL6 = jjdVarF2.isNull(iP11) ? null : jjdVarF2.L(iP11);
                        String strL7 = jjdVarF2.isNull(iP12) ? null : jjdVarF2.L(iP12);
                        String strL8 = jjdVarF2.isNull(iP13) ? null : jjdVarF2.L(iP13);
                        iP14 = iP14;
                        String strL9 = jjdVarF2.isNull(iP14) ? null : jjdVarF2.L(iP14);
                        int i3 = iP15;
                        Integer num4 = jjdVarF2.isNull(i3) ? null : new Integer((int) jjdVarF2.getLong(i3));
                        int i4 = iP16;
                        String strL10 = jjdVarF2.isNull(i4) ? null : jjdVarF2.L(i4);
                        int i5 = iP17;
                        String strL11 = jjdVarF2.isNull(i5) ? null : jjdVarF2.L(i5);
                        int i6 = iP;
                        int i7 = iP18;
                        String strL12 = jjdVarF2.isNull(i7) ? null : jjdVarF2.L(i7);
                        iP18 = i7;
                        int i8 = iP19;
                        long j3 = jjdVarF2.getLong(i8);
                        iP19 = i8;
                        int i9 = iP20;
                        rb9 rb9Var = new rb9(j2, strL, num, strL2, num2, wh9VarO, strL3, num3, strL4, strL5, strL6, strL7, strL8, strL9, num4, strL10, strL11, strL12, j3, jjdVarF2.getLong(i9));
                        iP20 = i9;
                        jjdVar = jjdVarF2;
                        ArrayList arrayList2 = arrayList;
                        try {
                            arrayList2.add(rb9Var);
                            iP = i6;
                            iP16 = i4;
                            iP2 = iP2;
                            iP15 = i3;
                            arrayList = arrayList2;
                            jjdVarF2 = jjdVar;
                            iP17 = i5;
                            iP3 = iP3;
                        } catch (Throwable th3) {
                            th = th3;
                            jjdVar.close();
                            throw th;
                        }
                        break;
                    }
                    jjd jjdVar2 = jjdVarF2;
                    ArrayList arrayList3 = arrayList;
                    jjdVar2.close();
                    return arrayList3;
                } catch (Throwable th4) {
                    th = th4;
                    jjdVar = jjdVarF2;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nk3(String str, List list, int i, qb9 qb9Var, wh9 wh9Var, long j, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 2;
        this.y = str;
        this.D = list;
        this.C = i;
        this.A = qb9Var;
        this.B = wh9Var;
        this.z = j;
    }
}
