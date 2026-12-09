package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class mb9 extends ojg implements ut5 {
    public final /* synthetic */ int A;
    public final /* synthetic */ qb9 B;
    public final /* synthetic */ wh9 C;
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;
    public final /* synthetic */ String y;
    public final /* synthetic */ List z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mb9(String str, List list, int i, qb9 qb9Var, wh9 wh9Var, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = str;
        this.z = list;
        this.A = i;
        this.B = qb9Var;
        this.C = wh9Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        bjd bjdVar = (bjd) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                break;
        }
        return ((mb9) v(ja3Var, bjdVar)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                mb9 mb9Var = new mb9(this.y, this.z, this.A, this.B, this.C, ja3Var, (byte) 0);
                mb9Var.x = obj;
                return mb9Var;
            default:
                mb9 mb9Var2 = new mb9(this.y, this.z, this.A, this.B, this.C, ja3Var, (byte) 1);
                mb9Var2.x = obj;
                return mb9Var2;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Exception {
        byte b = this.w;
        String str = "fanart_url";
        wh9 wh9Var = this.C;
        int i = this.A;
        List list = this.z;
        String str2 = this.y;
        switch (b) {
            case 0:
                String str3 = "fanart_url";
                bjd bjdVar = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF0 = bjdVar.f0(str2);
                try {
                    Iterator it = list.iterator();
                    int i2 = 1;
                    while (it.hasNext()) {
                        jjdVarF0.A(i2, (String) it.next());
                        i2++;
                        str3 = str3;
                    }
                    jjdVarF0.A(i + 1, hi2.j(wh9Var));
                    int iP = dtk.p(jjdVarF0, "id");
                    int iP2 = dtk.p(jjdVarF0, "backend_id");
                    int iP3 = dtk.p(jjdVarF0, "tmdb_id");
                    int iP4 = dtk.p(jjdVarF0, "imdb_id");
                    int iP5 = dtk.p(jjdVarF0, "tvdb_id");
                    int iP6 = dtk.p(jjdVarF0, "media_type");
                    int iP7 = dtk.p(jjdVarF0, "title");
                    int iP8 = dtk.p(jjdVarF0, "year");
                    int iP9 = dtk.p(jjdVarF0, "overview");
                    int iP10 = dtk.p(jjdVarF0, "network");
                    int iP11 = dtk.p(jjdVarF0, "release_date");
                    int iP12 = dtk.p(jjdVarF0, "first_aired");
                    int iP13 = dtk.p(jjdVarF0, "poster_url");
                    int iP14 = dtk.p(jjdVarF0, str3);
                    int iP15 = dtk.p(jjdVarF0, "runtime");
                    int iP16 = dtk.p(jjdVarF0, "genres");
                    int iP17 = dtk.p(jjdVarF0, "certification");
                    int iP18 = dtk.p(jjdVarF0, "poster_colors");
                    int iP19 = dtk.p(jjdVarF0, "cached_at");
                    int iP20 = dtk.p(jjdVarF0, "updated_at");
                    ArrayList arrayList = new ArrayList();
                    while (jjdVarF0.Z()) {
                        long j = jjdVarF0.getLong(iP);
                        String strL = jjdVarF0.L(iP2);
                        Integer num = jjdVarF0.isNull(iP3) ? null : new Integer((int) jjdVarF0.getLong(iP3));
                        String strL2 = jjdVarF0.isNull(iP4) ? null : jjdVarF0.L(iP4);
                        Integer num2 = jjdVarF0.isNull(iP5) ? null : new Integer((int) jjdVarF0.getLong(iP5));
                        wh9 wh9VarO = hi2.o(jjdVarF0.L(iP6));
                        String strL3 = jjdVarF0.isNull(iP7) ? null : jjdVarF0.L(iP7);
                        Integer num3 = jjdVarF0.isNull(iP8) ? null : new Integer((int) jjdVarF0.getLong(iP8));
                        String strL4 = jjdVarF0.isNull(iP9) ? null : jjdVarF0.L(iP9);
                        String strL5 = jjdVarF0.isNull(iP10) ? null : jjdVarF0.L(iP10);
                        String strL6 = jjdVarF0.isNull(iP11) ? null : jjdVarF0.L(iP11);
                        String strL7 = jjdVarF0.isNull(iP12) ? null : jjdVarF0.L(iP12);
                        String strL8 = jjdVarF0.isNull(iP13) ? null : jjdVarF0.L(iP13);
                        String strL9 = jjdVarF0.isNull(iP14) ? null : jjdVarF0.L(iP14);
                        int i3 = iP15;
                        Integer num4 = jjdVarF0.isNull(i3) ? null : new Integer((int) jjdVarF0.getLong(i3));
                        int i4 = iP16;
                        String strL10 = jjdVarF0.isNull(i4) ? null : jjdVarF0.L(i4);
                        int i5 = iP17;
                        String strL11 = jjdVarF0.isNull(i5) ? null : jjdVarF0.L(i5);
                        int i6 = iP18;
                        String strL12 = jjdVarF0.isNull(i6) ? null : jjdVarF0.L(i6);
                        iP18 = i6;
                        int i7 = iP19;
                        long j2 = jjdVarF0.getLong(i7);
                        iP19 = i7;
                        int i8 = iP20;
                        iP20 = i8;
                        arrayList.add(new rb9(j, strL, num, strL2, num2, wh9VarO, strL3, num3, strL4, strL5, strL6, strL7, strL8, strL9, num4, strL10, strL11, strL12, j2, jjdVarF0.getLong(i8)));
                        iP3 = iP3;
                        iP15 = i3;
                        iP17 = i5;
                        iP16 = i4;
                        iP = iP;
                        iP2 = iP2;
                        break;
                    }
                    return arrayList;
                } finally {
                    jjdVarF0.close();
                }
            default:
                bjd bjdVar2 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF1 = bjdVar2.f0(str2);
                try {
                    Iterator it2 = list.iterator();
                    int i9 = 1;
                    while (it2.hasNext()) {
                        jjdVarF1.A(i9, (String) it2.next());
                        i9++;
                        str = str;
                    }
                    String str4 = str;
                    jjdVarF1.A(i + 1, wh9Var.name());
                    int iP21 = dtk.p(jjdVarF1, "id");
                    int iP22 = dtk.p(jjdVarF1, "backend_id");
                    int iP23 = dtk.p(jjdVarF1, "tmdb_id");
                    int iP24 = dtk.p(jjdVarF1, "imdb_id");
                    int iP25 = dtk.p(jjdVarF1, "tvdb_id");
                    int iP26 = dtk.p(jjdVarF1, "media_type");
                    int iP27 = dtk.p(jjdVarF1, "title");
                    int iP28 = dtk.p(jjdVarF1, "year");
                    int iP29 = dtk.p(jjdVarF1, "overview");
                    int iP30 = dtk.p(jjdVarF1, "network");
                    int iP31 = dtk.p(jjdVarF1, "release_date");
                    int iP32 = dtk.p(jjdVarF1, "first_aired");
                    int iP33 = dtk.p(jjdVarF1, "poster_url");
                    int iP34 = dtk.p(jjdVarF1, str4);
                    int iP35 = dtk.p(jjdVarF1, "runtime");
                    int iP36 = dtk.p(jjdVarF1, "genres");
                    int iP37 = dtk.p(jjdVarF1, "certification");
                    int iP38 = dtk.p(jjdVarF1, "poster_colors");
                    int iP39 = dtk.p(jjdVarF1, "cached_at");
                    int iP40 = dtk.p(jjdVarF1, "updated_at");
                    ArrayList arrayList2 = new ArrayList();
                    while (jjdVarF1.Z()) {
                        long j3 = jjdVarF1.getLong(iP21);
                        String strL13 = jjdVarF1.L(iP22);
                        Integer num5 = jjdVarF1.isNull(iP23) ? null : new Integer((int) jjdVarF1.getLong(iP23));
                        String strL14 = jjdVarF1.isNull(iP24) ? null : jjdVarF1.L(iP24);
                        Integer num6 = jjdVarF1.isNull(iP25) ? null : new Integer((int) jjdVarF1.getLong(iP25));
                        wh9 wh9VarO2 = hi2.o(jjdVarF1.L(iP26));
                        String strL15 = jjdVarF1.isNull(iP27) ? null : jjdVarF1.L(iP27);
                        Integer num7 = jjdVarF1.isNull(iP28) ? null : new Integer((int) jjdVarF1.getLong(iP28));
                        String strL16 = jjdVarF1.isNull(iP29) ? null : jjdVarF1.L(iP29);
                        String strL17 = jjdVarF1.isNull(iP30) ? null : jjdVarF1.L(iP30);
                        String strL18 = jjdVarF1.isNull(iP31) ? null : jjdVarF1.L(iP31);
                        String strL19 = jjdVarF1.isNull(iP32) ? null : jjdVarF1.L(iP32);
                        String strL20 = jjdVarF1.isNull(iP33) ? null : jjdVarF1.L(iP33);
                        String strL21 = jjdVarF1.isNull(iP34) ? null : jjdVarF1.L(iP34);
                        int i10 = iP35;
                        Integer num8 = jjdVarF1.isNull(i10) ? null : new Integer((int) jjdVarF1.getLong(i10));
                        int i11 = iP36;
                        String strL22 = jjdVarF1.isNull(i11) ? null : jjdVarF1.L(i11);
                        int i12 = iP37;
                        String strL23 = jjdVarF1.isNull(i12) ? null : jjdVarF1.L(i12);
                        int i13 = iP38;
                        String strL24 = jjdVarF1.isNull(i13) ? null : jjdVarF1.L(i13);
                        iP38 = i13;
                        int i14 = iP39;
                        long j4 = jjdVarF1.getLong(i14);
                        iP39 = i14;
                        int i15 = iP40;
                        iP40 = i15;
                        arrayList2.add(new rb9(j3, strL13, num5, strL14, num6, wh9VarO2, strL15, num7, strL16, strL17, strL18, strL19, strL20, strL21, num8, strL22, strL23, strL24, j4, jjdVarF1.getLong(i15)));
                        iP23 = iP23;
                        iP35 = i10;
                        iP37 = i12;
                        iP36 = i11;
                        iP21 = iP21;
                        iP22 = iP22;
                        break;
                    }
                    return arrayList2;
                } finally {
                    jjdVarF1.close();
                }
        }
    }
}
