package defpackage;

import android.content.res.Resources;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class md2 implements xt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ m7a t;
    public final /* synthetic */ Resources u;

    public /* synthetic */ md2(m7a m7aVar, Resources resources, byte b) {
        this.q = b;
        this.t = m7aVar;
        this.u = resources;
    }

    @Override // defpackage.xt5
    public final Object q(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        byte b = this.q;
        woi woiVar = woi.a;
        Resources resources = this.u;
        m7a m7aVar = this.t;
        switch (b) {
            case 0:
                String str = (String) obj;
                String str2 = (String) obj2;
                String str3 = (String) obj3;
                Integer num = (Integer) obj4;
                int iIntValue = num.intValue();
                Integer num2 = (Integer) obj5;
                int iIntValue2 = num2.intValue();
                str.getClass();
                str2.getClass();
                str3.getClass();
                m7aVar.f(new oyb(c1e.z, (String) null, str, wh9.w, ez1.V(resources, str3, iIntValue, iIntValue2), (String) null, str2, num, num2, 34));
                break;
            default:
                String str4 = (String) obj;
                String str5 = (String) obj2;
                String str6 = (String) obj3;
                Integer num3 = (Integer) obj4;
                int iIntValue3 = num3.intValue();
                Integer num4 = (Integer) obj5;
                int iIntValue4 = num4.intValue();
                str4.getClass();
                str5.getClass();
                str6.getClass();
                m7aVar.f(new oyb(c1e.z, (String) null, str4, wh9.w, ez1.V(resources, str6, iIntValue3, iIntValue4), (String) null, str5, num3, num4, 34));
                break;
        }
        return woiVar;
    }
}
