package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class fu4 extends ojg implements ut5 {
    public final /* synthetic */ int A;
    public final /* synthetic */ boolean B;
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;
    public final /* synthetic */ String y;
    public final /* synthetic */ List z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fu4(String str, List list, int i, boolean z, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = str;
        this.z = list;
        this.A = i;
        this.B = z;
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
        return ((fu4) v(ja3Var, bjdVar)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                fu4 fu4Var = new fu4(this.y, this.z, this.A, this.B, ja3Var, (byte) 0);
                fu4Var.x = obj;
                return fu4Var;
            default:
                fu4 fu4Var2 = new fu4(this.y, this.z, this.A, this.B, ja3Var, (byte) 1);
                fu4Var2.x = obj;
                return fu4Var2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.bd1
    public final Object x(Object obj) throws Exception {
        byte b = this.w;
        boolean z = this.B;
        String str = this.y;
        List list = this.z;
        int i = this.A;
        switch (b) {
            case 0:
                int i2 = 1;
                bjd bjdVar = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF0 = bjdVar.f0(str);
                try {
                    Iterator it = list.iterator();
                    int i3 = 1;
                    while (it.hasNext()) {
                        jjdVarF0.A(i3, (String) it.next());
                        i3++;
                    }
                    jjdVarF0.e(i + 1, z ? 1L : 0L);
                    ArrayList arrayList = new ArrayList();
                    while (jjdVarF0.Z()) {
                        int i4 = i2;
                        arrayList.add(new xv4(jjdVarF0.L(0), (int) jjdVarF0.getLong(i4), (int) jjdVarF0.getLong(2), jjdVarF0.isNull(3) ? null : jjdVarF0.L(3), ((int) jjdVarF0.getLong(4)) != 0 ? i4 : 0));
                        i2 = i4;
                        break;
                    }
                    return arrayList;
                } finally {
                    jjdVarF0.close();
                }
            default:
                bjd bjdVar2 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF1 = bjdVar2.f0(str);
                try {
                    Iterator it2 = list.iterator();
                    int i5 = 1;
                    while (it2.hasNext()) {
                        jjdVarF1.A(i5, (String) it2.next());
                        i5++;
                    }
                    jjdVarF1.e(i + 1, z ? 1L : 0L);
                    int i6 = i + 2;
                    Iterator it3 = list.iterator();
                    while (it3.hasNext()) {
                        jjdVarF1.A(i6, (String) it3.next());
                        i6++;
                    }
                    int iP = dtk.p(jjdVarF1, "id");
                    int iP2 = dtk.p(jjdVarF1, "show_backend_id");
                    int iP3 = dtk.p(jjdVarF1, "season_number");
                    int iP4 = dtk.p(jjdVarF1, "episode_number");
                    int iP5 = dtk.p(jjdVarF1, "backend_id");
                    int iP6 = dtk.p(jjdVarF1, "tmdb_id");
                    int iP7 = dtk.p(jjdVarF1, "imdb_id");
                    int iP8 = dtk.p(jjdVarF1, "first_aired");
                    int iP9 = dtk.p(jjdVarF1, "title");
                    int iP10 = dtk.p(jjdVarF1, "is_watched");
                    int iP11 = dtk.p(jjdVarF1, "watched_at");
                    int iP12 = dtk.p(jjdVarF1, "user_rating");
                    int iP13 = dtk.p(jjdVarF1, "user_rating_precise");
                    int iP14 = dtk.p(jjdVarF1, "rated_at");
                    int iP15 = dtk.p(jjdVarF1, "runtime");
                    int iP16 = dtk.p(jjdVarF1, "rating");
                    int iP17 = dtk.p(jjdVarF1, "plays");
                    int iP18 = dtk.p(jjdVarF1, "episode_type");
                    int iP19 = dtk.p(jjdVarF1, "tvdb_id");
                    int iP20 = dtk.p(jjdVarF1, "still_url");
                    int iP21 = dtk.p(jjdVarF1, "rating_remote_confirmed");
                    int iP22 = dtk.p(jjdVarF1, "watched_remote_confirmed");
                    ArrayList arrayList2 = new ArrayList();
                    while (jjdVarF1.Z()) {
                        long j = jjdVarF1.getLong(iP);
                        String strL = jjdVarF1.L(iP2);
                        int i7 = iP14;
                        ArrayList arrayList3 = arrayList2;
                        int i8 = (int) jjdVarF1.getLong(iP3);
                        int i9 = iP2;
                        int i10 = iP3;
                        int i11 = (int) jjdVarF1.getLong(iP4);
                        String strL2 = jjdVarF1.isNull(iP5) ? null : jjdVarF1.L(iP5);
                        Integer num = jjdVarF1.isNull(iP6) ? null : new Integer((int) jjdVarF1.getLong(iP6));
                        String strL3 = jjdVarF1.isNull(iP7) ? null : jjdVarF1.L(iP7);
                        String strL4 = jjdVarF1.isNull(iP8) ? null : jjdVarF1.L(iP8);
                        String strL5 = jjdVarF1.isNull(iP9) ? null : jjdVarF1.L(iP9);
                        boolean z2 = ((int) jjdVarF1.getLong(iP10)) != 0;
                        String strL6 = jjdVarF1.isNull(iP11) ? null : jjdVarF1.L(iP11);
                        Integer num2 = jjdVarF1.isNull(iP12) ? null : new Integer((int) jjdVarF1.getLong(iP12));
                        Double d = jjdVarF1.isNull(iP13) ? null : new Double(jjdVarF1.getDouble(iP13));
                        String strL7 = jjdVarF1.isNull(i7) ? null : jjdVarF1.L(i7);
                        int i12 = iP15;
                        Integer num3 = jjdVarF1.isNull(i12) ? null : new Integer((int) jjdVarF1.getLong(i12));
                        int i13 = iP16;
                        Double d2 = jjdVarF1.isNull(i13) ? null : new Double(jjdVarF1.getDouble(i13));
                        int i14 = iP17;
                        int i15 = (int) jjdVarF1.getLong(i14);
                        int i16 = iP18;
                        String strL8 = jjdVarF1.isNull(i16) ? null : jjdVarF1.L(i16);
                        iP17 = i14;
                        int i17 = iP19;
                        String strL9 = jjdVarF1.isNull(i17) ? null : jjdVarF1.L(i17);
                        iP19 = i17;
                        iP20 = iP20;
                        int i18 = iP22;
                        arrayList3.add(new lv4(j, strL, i8, i11, strL2, num, strL3, strL4, strL5, z2, strL6, num2, d, strL7, num3, d2, i15, strL8, strL9, jjdVarF1.isNull(iP20) ? null : jjdVarF1.L(iP20), ((int) jjdVarF1.getLong(iP21)) != 0, ((int) jjdVarF1.getLong(i18)) != 0));
                        iP22 = i18;
                        iP2 = i9;
                        iP14 = i7;
                        iP3 = i10;
                        arrayList2 = arrayList3;
                        iP4 = iP4;
                        iP15 = i12;
                        iP18 = i16;
                        iP13 = iP13;
                        iP16 = i13;
                        iP21 = iP21;
                        iP = iP;
                        break;
                    }
                    return arrayList2;
                } finally {
                    jjdVarF1.close();
                }
        }
    }
}
