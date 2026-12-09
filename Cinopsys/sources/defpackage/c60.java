package defpackage;

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class c60 extends ojg implements ut5 {
    public byte A;
    public /* synthetic */ Object B;
    public final /* synthetic */ bm2 C;
    public String w;
    public ArrayList x;
    public Charset y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c60(bm2 bm2Var, ja3 ja3Var) {
        super(2, ja3Var);
        this.C = bm2Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        return ((c60) v((ja3) obj2, (up6) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        c60 c60Var = new c60(this.C, ja3Var);
        c60Var.B = obj;
        return c60Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        String str;
        Object acdVar;
        int i;
        Charset charset;
        ArrayList arrayList;
        ArrayList arrayList2;
        String str2;
        up6 up6Var = (up6) this.B;
        byte b = this.A;
        jc3 jc3Var = jc3.q;
        if (b != 0) {
            if (b == 1) {
                i = this.z;
                charset = this.y;
                arrayList = this.x;
                str = this.w;
                d26.N(obj);
            } else {
                if (b != 2) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                i = this.z;
                charset = this.y;
                ArrayList arrayList3 = this.x;
                String str3 = this.w;
                d26.N(obj);
                str2 = str3;
                arrayList2 = arrayList3;
            }
            return new z50(i, str2, arrayList2, charset, (byte[]) obj);
        }
        d26.N(obj);
        int i2 = up6Var.e().q;
        str = up6Var.e().t;
        Set<Map.Entry> setA = up6Var.a().a();
        ArrayList arrayList4 = new ArrayList();
        for (Map.Entry entry : setA) {
            String str4 = (String) entry.getKey();
            List list = (List) entry.getValue();
            ArrayList arrayList5 = new ArrayList(rl2.t0(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                lra.A(str4, (String) it.next(), arrayList5);
            }
            vl2.x0(arrayList4, arrayList5);
        }
        try {
            acdVar = ul8.m(up6Var);
        } catch (Throwable th) {
            acdVar = new acd(th);
        }
        if (acdVar instanceof acd) {
            acdVar = null;
        }
        Charset charset2 = (Charset) acdVar;
        this.B = null;
        this.w = str;
        this.x = arrayList4;
        this.y = charset2;
        this.z = i2;
        this.A = (byte) 1;
        Object objR = leg.R(up6Var, this);
        if (objR != jc3Var) {
            i = i2;
            obj = objR;
            charset = charset2;
            arrayList = arrayList4;
        }
        return jc3Var;
        this.B = null;
        this.w = str;
        this.x = arrayList;
        this.y = charset;
        this.z = i;
        this.A = (byte) 2;
        obj = v76.d0((zs1) obj, this);
        if (obj != jc3Var) {
            arrayList2 = arrayList;
            str2 = str;
            return new z50(i, str2, arrayList2, charset, (byte[]) obj);
        }
        return jc3Var;
    }
}
