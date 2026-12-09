package defpackage;

import android.view.WindowInsets;
import android.view.WindowInsetsAnimation;
import android.view.WindowInsetsAnimation$Callback;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class k9k extends WindowInsetsAnimation$Callback {
    public final p42 a;
    public List b;
    public ArrayList c;
    public final HashMap d;

    public k9k(p42 p42Var) {
        super(p42Var.q);
        this.d = new HashMap();
        this.a = p42Var;
    }

    public final n9k a(WindowInsetsAnimation windowInsetsAnimation) {
        HashMap map = this.d;
        n9k n9kVar = (n9k) map.get(windowInsetsAnimation);
        if (n9kVar != null) {
            return n9kVar;
        }
        n9k n9kVar2 = new n9k(0, null, 0L);
        n9kVar2.a = new l9k(windowInsetsAnimation);
        map.put(windowInsetsAnimation, n9kVar2);
        return n9kVar2;
    }

    public final void onEnd(WindowInsetsAnimation windowInsetsAnimation) {
        this.a.a(a(windowInsetsAnimation));
        this.d.remove(windowInsetsAnimation);
    }

    public final void onPrepare(WindowInsetsAnimation windowInsetsAnimation) {
        this.a.b(a(windowInsetsAnimation));
    }

    public final WindowInsets onProgress(WindowInsets windowInsets, List list) {
        ArrayList arrayList = this.c;
        if (arrayList == null) {
            ArrayList arrayList2 = new ArrayList(list.size());
            this.c = arrayList2;
            this.b = Collections.unmodifiableList(arrayList2);
        } else {
            arrayList.clear();
        }
        for (int size = list.size() - 1; size >= 0; size--) {
            WindowInsetsAnimation windowInsetsAnimationF = vm4.f(list.get(size));
            n9k n9kVarA = a(windowInsetsAnimationF);
            n9kVarA.a.d(windowInsetsAnimationF.getFraction());
            this.c.add(n9kVarA);
        }
        return this.a.c(hak.c(windowInsets, null), this.b).b();
    }

    public final WindowInsetsAnimation.Bounds onStart(WindowInsetsAnimation windowInsetsAnimation, WindowInsetsAnimation.Bounds bounds) {
        return this.a.d(a(windowInsetsAnimation), j27.Y(bounds)).X();
    }
}
