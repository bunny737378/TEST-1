package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class joi {
    public final int a;
    public final kzf b;
    public final kzf c;

    public joi(int i, List list, List list2) {
        this.a = i;
        if (!(i >= 0)) {
            m17.a("Capacity must be a positive integer");
        }
        if (!(list.size() + list2.size() <= i)) {
            m17.a("Initial list of undo and redo operations have a size greater than the given capacity.");
        }
        kzf kzfVar = new kzf();
        kzfVar.addAll(list);
        this.b = kzfVar;
        kzf kzfVar2 = new kzf();
        kzfVar2.addAll(list2);
        this.c = kzfVar2;
    }
}
