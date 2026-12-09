package defpackage;

import android.util.Log;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class qae extends ojg implements ut5 {
    public lae A;
    public xbe B;
    public byte C;
    public final /* synthetic */ sae D;
    public final /* synthetic */ lae E;
    public l37 w;
    public sae x;
    public nae y;
    public nd5 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qae(sae saeVar, lae laeVar, ja3 ja3Var) {
        super(2, ja3Var);
        this.D = saeVar;
        this.E = laeVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        return ((qae) v((ja3) obj2, (hc3) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        return new qae(this.D, this.E, ja3Var);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x007c  */
    /* JADX WARN: Code duplicated, block: B:24:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:25:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:27:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:28:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:31:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:32:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:34:0x00db  */
    @Override // defpackage.bd1
    public final Object x(Object obj) {
        Object objA;
        Object objG;
        l37 l37Var;
        nae naeVar;
        nd5 nd5Var;
        xbe xbeVar;
        lae laeVar;
        Object objB;
        lae laeVar2;
        String str;
        ge3 ge3Var;
        sn3 sn3Var;
        sn3 sn3Var2;
        sn3 sn3Var3;
        String str2;
        sn3 sn3Var4;
        ge3 ge3Var2;
        byte b = this.C;
        sae saeVar = this.D;
        jc3 jc3Var = jc3.q;
        if (b == 0) {
            d26.N(obj);
            this.C = (byte) 1;
            int i = sae.g;
            objA = saeVar.a(this);
            if (objA != jc3Var) {
            }
            return jc3Var;
        }
        if (b == 1) {
            d26.N(obj);
            objA = obj;
        } else {
            if (b == 2) {
                d26.N(obj);
                objG = obj;
                l37Var = (l37) objG;
                naeVar = nae.a;
                nd5Var = saeVar.a;
                xbeVar = saeVar.c;
                bf5 bf5Var = bf5.a;
                this.w = l37Var;
                this.x = saeVar;
                this.y = naeVar;
                this.z = nd5Var;
                laeVar = this.E;
                this.A = laeVar;
                this.B = xbeVar;
                this.C = (byte) 3;
                objB = bf5Var.b(this);
                if (objB != jc3Var) {
                    laeVar2 = laeVar;
                }
                return jc3Var;
            }
            if (b != 3) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            xbe xbeVar2 = this.B;
            laeVar2 = this.A;
            nd5Var = this.z;
            naeVar = this.y;
            saeVar = this.x;
            l37 l37Var2 = this.w;
            d26.N(obj);
            xbeVar = xbeVar2;
            l37Var = l37Var2;
            objB = obj;
        }
        Map map = (Map) objB;
        String str3 = l37Var.a;
        str = l37Var.b;
        naeVar.getClass();
        nd5Var.getClass();
        laeVar2.getClass();
        xbeVar.getClass();
        map.getClass();
        str.getClass();
        String str4 = laeVar2.a;
        String str5 = laeVar2.b;
        int i2 = laeVar2.c;
        long j = laeVar2.d;
        ge3Var = (ge3) map.get(lbe.t);
        sn3Var = sn3.v;
        sn3Var2 = sn3.u;
        sn3Var3 = sn3.t;
        if (ge3Var == null) {
            str2 = str;
            sn3Var4 = sn3Var3;
        } else {
            str2 = str;
            if (ge3Var.a.k()) {
                sn3Var4 = sn3Var2;
            } else {
                sn3Var4 = sn3Var;
            }
        }
        ge3Var2 = (ge3) map.get(lbe.q);
        if (ge3Var2 == null) {
            sn3Var = sn3Var3;
        } else if (ge3Var2.a.k()) {
            sn3Var = sn3Var2;
        }
        mae maeVar = new mae(new vae(str4, str5, i2, j, new tn3(sn3Var4, sn3Var, xbeVar.a()), str3, str2), nae.a(nd5Var));
        int i3 = sae.g;
        saeVar.getClass();
        try {
            saeVar.d.a(maeVar);
            Log.d("FirebaseSessions", "Successfully logged Session Start event.");
        } catch (RuntimeException e) {
            Log.e("FirebaseSessions", "Error logging Session Start event to DataTransport: ", e);
        }
        return woi.a;
        if (((Boolean) objA).booleanValue()) {
            wd5 wd5Var = saeVar.b;
            this.C = (byte) 2;
            objG = l37.c.g(wd5Var, this);
            if (objG != jc3Var) {
                l37Var = (l37) objG;
                naeVar = nae.a;
                nd5Var = saeVar.a;
                xbeVar = saeVar.c;
                bf5 bf5Var2 = bf5.a;
                this.w = l37Var;
                this.x = saeVar;
                this.y = naeVar;
                this.z = nd5Var;
                laeVar = this.E;
                this.A = laeVar;
                this.B = xbeVar;
                this.C = (byte) 3;
                objB = bf5Var2.b(this);
                if (objB != jc3Var) {
                    laeVar2 = laeVar;
                    Map map2 = (Map) objB;
                    String str6 = l37Var.a;
                    str = l37Var.b;
                    naeVar.getClass();
                    nd5Var.getClass();
                    laeVar2.getClass();
                    xbeVar.getClass();
                    map2.getClass();
                    str.getClass();
                    String str7 = laeVar2.a;
                    String str8 = laeVar2.b;
                    int i4 = laeVar2.c;
                    long j2 = laeVar2.d;
                    ge3Var = (ge3) map2.get(lbe.t);
                    sn3Var = sn3.v;
                    sn3Var2 = sn3.u;
                    sn3Var3 = sn3.t;
                    if (ge3Var == null) {
                        str2 = str;
                        sn3Var4 = sn3Var3;
                    } else {
                        str2 = str;
                        if (ge3Var.a.k()) {
                            sn3Var4 = sn3Var2;
                        } else {
                            sn3Var4 = sn3Var;
                        }
                    }
                    ge3Var2 = (ge3) map2.get(lbe.q);
                    if (ge3Var2 == null) {
                        sn3Var = sn3Var3;
                    } else if (ge3Var2.a.k()) {
                        sn3Var = sn3Var2;
                    }
                    mae maeVar2 = new mae(new vae(str7, str8, i4, j2, new tn3(sn3Var4, sn3Var, xbeVar.a()), str6, str2), nae.a(nd5Var));
                    int i5 = sae.g;
                    saeVar.getClass();
                    saeVar.d.a(maeVar2);
                    Log.d("FirebaseSessions", "Successfully logged Session Start event.");
                }
            }
            return jc3Var;
        }
        return woi.a;
    }
}
