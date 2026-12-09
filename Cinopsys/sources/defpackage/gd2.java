package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class gd2 implements vt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ m7a t;

    public /* synthetic */ gd2(m7a m7aVar, byte b) {
        this.q = b;
        this.t = m7aVar;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        byte b = this.q;
        woi woiVar = woi.a;
        m7a m7aVar = this.t;
        switch (b) {
            case 0:
                String str = (String) obj;
                int iIntValue = ((Integer) obj2).intValue();
                Integer num = (Integer) obj3;
                num.getClass();
                str.getClass();
                m7aVar.f(new exd(str, iIntValue, (Integer) null, num, 4));
                break;
            case 1:
                String str2 = (String) obj;
                str2.getClass();
                m7aVar.f(new exd(str2, ((Integer) obj2).intValue(), (Integer) obj3, (Integer) null, 8));
                break;
            case 2:
                String str3 = (String) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                int iIntValue3 = ((Integer) obj3).intValue();
                str3.getClass();
                m7aVar.f(new ot4(str3, iIntValue2, iIntValue3, null));
                break;
            case 3:
                String str4 = (String) obj;
                str4.getClass();
                m7aVar.f(new exd(str4, ((Integer) obj2).intValue(), (Integer) obj3, (Integer) null, 8));
                break;
            case 4:
                String str5 = (String) obj;
                str5.getClass();
                m7aVar.f(new exd(str5, ((Integer) obj2).intValue(), (Integer) obj3, (Integer) null, 8));
                break;
            case 5:
                String str6 = (String) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                int iIntValue5 = ((Integer) obj3).intValue();
                str6.getClass();
                m7aVar.f(new ot4(str6, iIntValue4, iIntValue5, null));
                break;
            default:
                m7aVar.f(new sz7((String) obj, (String) obj2, (String) obj3));
                break;
        }
        return woiVar;
    }
}
