package com.agit.atm.utils

import android.content.Context
import android.util.AttributeSet
import android.widget.LinearLayout
import android.widget.TextView
import com.agit.atm.R

class DetailRow @JvmOverloads constructor(
    context: Context, attrs: AttributeSet? = null, defStyleAttr: Int = 0
) : LinearLayout(context, attrs, defStyleAttr) {

    private val labelView: TextView
    private val valueView: TextView

    init {
        orientation = HORIZONTAL
        setPadding(0, 8, 0, 8)
        inflate(context, R.layout.view_detail_row, this)

        labelView = findViewById(R.id.tvLabel)
        valueView = findViewById(R.id.tvValue)

        attrs?.let {
            val a = context.obtainStyledAttributes(it, R.styleable.DetailRow, 0, 0)
            labelView.text = a.getString(R.styleable.DetailRow_label) ?: ""
            valueView.text = a.getString(R.styleable.DetailRow_value) ?: ""
            a.recycle()
        }
    }

    fun setValue(text: String) {
        valueView.text = text
    }
}
