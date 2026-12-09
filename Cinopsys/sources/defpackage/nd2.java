package defpackage;

import android.content.res.Resources;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class nd2 implements wt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ m7a t;
    public final /* synthetic */ Resources u;

    public /* synthetic */ nd2(m7a m7aVar, Resources resources, byte b) {
        this.q = b;
        this.t = m7aVar;
        this.u = resources;
    }

    @Override // defpackage.wt5
    public final Object n(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.q;
        woi woiVar = woi.a;
        Resources resources = this.u;
        m7a m7aVar = this.t;
        switch (b) {
            case 0:
                String str = (String) obj;
                Integer num = (Integer) obj2;
                int iIntValue = num.intValue();
                String str2 = (String) obj3;
                String str3 = (String) obj4;
                str.getClass();
                str2.getClass();
                str3.getClass();
                m7aVar.f(new oyb(c1e.z, (String) null, (String) null, wh9.v, ez1.W(resources, str2, iIntValue), str3, str, num, (Integer) null, 262));
                break;
            case 1:
                String str4 = (String) obj;
                Integer num2 = (Integer) obj2;
                int iIntValue2 = num2.intValue();
                String str5 = (String) obj3;
                str4.getClass();
                str5.getClass();
                m7aVar.f(new oyb(c1e.z, (String) null, (String) null, wh9.v, ez1.W(resources, str5, iIntValue2), (String) obj4, str4, num2, (Integer) null, 262));
                break;
            default:
                String str6 = (String) obj;
                Integer num3 = (Integer) obj2;
                int iIntValue3 = num3.intValue();
                String str7 = (String) obj3;
                String str8 = (String) obj4;
                str6.getClass();
                str7.getClass();
                str8.getClass();
                m7aVar.f(new oyb(c1e.z, (String) null, (String) null, wh9.v, ez1.W(resources, str7, iIntValue3), str8, str6, num3, (Integer) null, 262));
                break;
        }
        return woiVar;
    }
}
