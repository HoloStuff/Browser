package com.android.internal.preference;

import android.content.Context;
import android.preference.DialogPreference;
import android.util.AttributeSet;

public class YesNoPreference extends DialogPreference {
    public YesNoPreference(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
    }

    public YesNoPreference(Context context, AttributeSet attrs) {
        this(context, attrs, android.R.attr.yesNoPreferenceStyle);
    }

    public YesNoPreference(Context context) {
        this(context, null);
    }
}
