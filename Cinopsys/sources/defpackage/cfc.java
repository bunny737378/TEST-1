package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import com.cinopsys.movieshows.R;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class cfc extends ojg implements ut5 {
    public int A;
    public boolean B;
    public /* synthetic */ Object C;
    public final /* synthetic */ l7k D;
    public final /* synthetic */ int E;
    public final /* synthetic */ jt4 F;
    public p1f w;
    public lv4 x;
    public String y;
    public String z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cfc(l7k l7kVar, int i, jt4 jt4Var, ja3 ja3Var) {
        super(2, ja3Var);
        this.D = l7kVar;
        this.E = i;
        this.F = jt4Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        return ((cfc) v((ja3) obj2, (efc) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        cfc cfcVar = new cfc(this.D, this.E, this.F, ja3Var);
        cfcVar.C = obj;
        return cfcVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        int i;
        Object objA;
        String str;
        p1f p1fVar;
        lv4 lv4Var;
        String str2;
        efc efcVar = (efc) this.C;
        boolean z = this.B;
        if (!z) {
            d26.N(obj);
            p1f p1fVar2 = efcVar.a;
            lv4 lv4Var2 = efcVar.b;
            int i2 = p1fVar2.y - p1fVar2.x;
            i = i2 < 0 ? 0 : i2;
            String str3 = p1fVar2.a;
            String str4 = efcVar.c;
            wh9 wh9Var = wh9.u;
            Integer num = p1fVar2.b;
            String str5 = p1fVar2.o;
            this.C = null;
            this.w = p1fVar2;
            this.x = lv4Var2;
            this.y = str3;
            this.z = str4;
            this.A = i;
            this.B = true;
            l7k l7kVar = this.D;
            objA = l7kVar.a(wh9Var, num, str3, str5, l7kVar.i, l7kVar.j, this);
            jc3 jc3Var = jc3.q;
            if (objA == jc3Var) {
                return jc3Var;
            }
            str = str3;
            p1fVar = p1fVar2;
            lv4Var = lv4Var2;
            str2 = str4;
        } else {
            if (!z) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            int i3 = this.A;
            String str6 = this.z;
            String str7 = this.y;
            lv4Var = this.x;
            p1fVar = this.w;
            d26.N(obj);
            i = i3;
            str2 = str6;
            str = str7;
            objA = obj;
        }
        Bitmap bitmap = (Bitmap) objA;
        String str8 = lv4Var.h;
        l7k l7kVar2 = this.D;
        String strL = u6e.L(l7kVar2.a, str8);
        if (strL == null) {
            strL = "";
        }
        String str9 = strL;
        String str10 = p1fVar.a;
        String str11 = p1fVar.m;
        int i4 = p1fVar.y;
        int i5 = lv4Var.c;
        int i6 = lv4Var.d;
        String str12 = lv4Var.i;
        String str13 = lv4Var.r;
        jt4 jt4Var = this.F;
        String str14 = jt4Var.e;
        boolean z2 = jt4Var.d;
        String str15 = str;
        StringBuilder sbT = tb2.t("cinopsys://progress/", str14, "/watching?show=", str10, "&season=");
        sbT.append(i5);
        sbT.append("&episode=");
        sbT.append(i6);
        qv4 qv4VarS = xuh.s(this.D, this.E, str10, i5, i6, str12, str13, sbT.toString());
        int i7 = lv4Var.c;
        int i8 = lv4Var.d;
        int i9 = p1fVar.x;
        int i10 = p1fVar.y;
        Context context = l7kVar2.a;
        String string = i > 0 ? context.getString(R.string.widget_episode_progress_remaining, new Integer(i9), new Integer(i4), new Integer(i)) : context.getString(R.string.widget_episode_progress, new Integer(i9), new Integer(i4));
        string.getClass();
        ConcurrentHashMap concurrentHashMap = m7k.a;
        String str16 = p1fVar.a;
        str16.getClass();
        boolean zContainsKey = m7k.a.containsKey(str16);
        String str17 = (z2 && o7g.j0(new Integer(i4), str11)) ? "movie" : "show";
        wv0 wv0Var = l7kVar2.d;
        String str18 = p1fVar.a;
        Integer num2 = p1fVar.b;
        return new c8k(str15, str2, bitmap, str9, qv4VarS, i7, i8, i9, i10, string, zContainsKey, rv3.a(str17, wv0Var, str18, num2 != null ? String.valueOf(num2.intValue()) : null, null, z2 && o7g.j0(new Integer(i4), str11), 112));
    }
}
