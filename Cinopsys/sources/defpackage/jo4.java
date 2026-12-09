package defpackage;

import androidx.emoji2.text.EmojiCompatInitializer;
import androidx.lifecycle.DefaultLifecycleObserver;

/* JADX INFO: loaded from: classes.dex */
public final class jo4 implements DefaultLifecycleObserver {
    public final /* synthetic */ ss7 q;

    public jo4(EmojiCompatInitializer emojiCompatInitializer, ss7 ss7Var) {
        this.q = ss7Var;
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onResume(ns7 ns7Var) {
        zsk.M().postDelayed(new mo4(), 500L);
        this.q.f(this);
    }
}
