package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class vc0 implements d66 {
    public final /* synthetic */ byte a;
    public final ArrayList b;

    public vc0(byte b) {
        this.a = b;
        switch (b) {
            case 4:
                this.b = new ArrayList();
                break;
            default:
                this.b = new ArrayList();
                break;
        }
    }

    @Override // defpackage.d66
    public final Object a(Object obj) {
        switch (this.a) {
            case 1:
                return ((vva) obj).b.a;
            case 2:
                Integer num = ((o9f) obj).b;
                num.getClass();
                return num;
            default:
                return (String) obj;
        }
    }

    @Override // defpackage.d66
    public final Iterator b() {
        byte b = this.a;
        ArrayList arrayList = this.b;
        switch (b) {
            case 1:
                break;
            case 2:
                break;
        }
        return arrayList.iterator();
    }

    public final void c(np5 np5Var) {
        boolean z = np5Var instanceof pca;
        ArrayList arrayList = this.b;
        if (z) {
            arrayList.add(np5Var);
            return;
        }
        if (!(np5Var instanceof b23)) {
            qp3.c();
            return;
        }
        ArrayList arrayList2 = ((b23) np5Var).a;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            arrayList.add((pca) obj);
        }
    }

    public final String d() {
        StringBuilder sb = new StringBuilder();
        int i = 0;
        while (true) {
            ArrayList arrayList = this.b;
            if (i >= arrayList.size()) {
                return sb.toString();
            }
            if (i != 0) {
                sb.append('\n');
            }
            sb.append(((v1g) arrayList.get(i)).a);
            i++;
        }
    }

    public final ArrayList e() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.b;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            y1g y1gVar = ((v1g) obj).b;
            if (y1gVar != null) {
                arrayList.add(y1gVar);
            }
        }
        return arrayList;
    }

    public /* synthetic */ vc0(ArrayList arrayList, byte b) {
        this.a = b;
        this.b = arrayList;
    }
}
