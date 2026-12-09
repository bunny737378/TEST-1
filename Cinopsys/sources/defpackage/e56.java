package defpackage;

import java.text.BreakIterator;

/* JADX INFO: loaded from: classes2.dex */
public final class e56 extends cs4 {
    public final BreakIterator D;

    public e56(CharSequence charSequence) {
        BreakIterator characterInstance = BreakIterator.getCharacterInstance();
        characterInstance.setText(charSequence.toString());
        this.D = characterInstance;
    }

    @Override // defpackage.cs4
    public final int Z(int i) {
        return this.D.following(i);
    }

    @Override // defpackage.cs4
    public final int a0(int i) {
        return this.D.preceding(i);
    }
}
