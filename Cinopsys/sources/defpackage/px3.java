package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class px3 implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ List t;

    public /* synthetic */ px3(List list, byte b) {
        this.q = b;
        this.t = list;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        List list = this.t;
        switch (b) {
            case 0:
                Object obj = list.get(2);
                obj.getClass();
                return (Integer) obj;
            case 1:
                return Integer.valueOf(list.size());
            case 2:
                return Integer.valueOf(list.size());
            case 3:
                return Integer.valueOf(list.size());
            case 4:
                return Integer.valueOf(list.size());
            case 5:
                return Integer.valueOf(list.size());
            default:
                return Integer.valueOf(list.size());
        }
    }
}
